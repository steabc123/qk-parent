package com.qk;

import com.baomidou.mybatisplus.annotation.TableField;
import com.qk.entity.Clue;
import com.qk.utils.NameConvertUtils;
import io.lettuce.core.ScriptOutputType;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.time.LocalDateTime;

public class ReflectionTest {
    @Test
    public void testRefection() throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException, NoSuchFieldException {
        //反射第一步：获取class对象
        /*
        三种方法获取class对象
        3、类名.class
        2、对象.getClass
        1、Class.forName("全类名")
         */
        Class<User> uc1 = User.class;
        System.out.println(uc1);

        User user = new User();
        Class<? extends User> uc2 = user.getClass();
        System.out.println(uc2);

        Class<?> uc3 = Class.forName("com.qk.User");
        System.out.println(uc3);
        System.out.println("-----------------------------------------------------");


        //通过
        Class<?> userClass = Class.forName("com.qk.User");
        Constructor<?>[] constructors = userClass.getConstructors();
        for (Constructor<?> constructor : constructors) {
            System.out.println(constructor);
        }
        System.out.println("-----------------------------------------------------");

        Constructor<?>[] declaredConstructors = userClass.getDeclaredConstructors();
        for (Constructor<?> declaredConstructor : declaredConstructors) {
            System.out.println(declaredConstructor);
        }

        System.out.println("-----------------------------------------------------");

        Constructor<?> constructor = userClass.getConstructor(Integer.class, String.class, Integer.class, LocalDateTime.class, LocalDateTime.class);
        System.out.println(constructor);

        System.out.println("-----------------------------------------------------");

        Constructor<?> declaredConstructor = userClass.getDeclaredConstructor(Integer.class, String.class, Integer.class);
        System.out.println(declaredConstructor);

        System.out.println("-----------------------------------------------------");

        User user1 = (User) constructor.newInstance(1,"zhangsan",23,LocalDateTime.now(),LocalDateTime.now());
        System.out.println(user1);

        System.out.println("-----------------------------------------------------");
        declaredConstructor.setAccessible(true);//暴力反射，设置私有可访问
        User user2 = (User) declaredConstructor.newInstance(2, "zhangsan", 23);
        System.out.println(user2);


        System.out.println("-----------------------------------------------------");
        Constructor<?> constructor1 = userClass.getConstructor();
        User user3 = (User)constructor1.newInstance();


        System.out.println("####################################################################################");
        //通过反射操作：获得属性Field

        Class<User> userClass1 = User.class;
        System.out.println("-----获取非私有属性-----");
        Field[] fields = userClass1.getFields();
        for (Field field : fields) {
            System.out.println(field);
        }

        System.out.println("-----获取非私有/私有属性-----");
        Field[] declaredfields = userClass1.getDeclaredFields();
        for (Field declaredfield : declaredfields) {
            System.out.println(declaredfield);
        }
        System.out.println("-----获取具体非私有属性-----");
        Field nikeName = userClass1.getField("nikeName");
        System.out.println(nikeName);

        System.out.println("-----获取具体非私有/私有属性-----");
        Field name = userClass1.getDeclaredField("name");
        System.out.println(name);

        User user4 = userClass1.newInstance();
        nikeName.set(user4,"zhangsan");
        Object o = nikeName.get(user4);
        System.out.println(o);

        name.setAccessible(true);
        name.set(user4,"lisi");
        Object o1 = name.get(user4);
        System.out.println(o1);


        System.out.println("====获取所有的非私有的方法");
        Class<User> userClass2 = User.class;

        System.out.println("获取所有公共的，且父类的");
        Method[] methods = userClass2.getMethods();
        for (Method method : methods) {
            System.out.println(method);
        }

        System.out.println("获取本类的，显示的所有方法");
        Method[] declaredMethods = userClass2.getDeclaredMethods();
        for (Method declaredMethod : declaredMethods) {
            System.out.println(declaredMethod);
        }

        System.out.println("获取公共的指定的方法");

        Method getName = userClass2.getMethod("getName");
        System.out.println(getName);

        Method setName = userClass2.getMethod("setName", String.class);
        System.out.println(setName);

        Method show = userClass2.getDeclaredMethod("show");
        System.out.println(show);


        User user5 = userClass2.newInstance();

        setName.invoke(user5, "fanxin");
        Object name1 = getName.invoke(user5);
        System.out.println(name1);

        show.setAccessible(true);
        show.invoke(user);

    }
    @Test
    public void testGenerateInsertSql(){
        //根据clue通过反射解析 类名+属性名 ==> insert语句
        //insert into 表名(字段名，。。。) value(#{属性名})
       /* Class<Clue> clueClass = Clue.class;
        String simpleName = clueClass.getSimpleName();
        System.out.println(simpleName);
        Field[] fields = clueClass.getDeclaredFields();
        for (Field field : fields) {
            System.out.println(field.getName());
        }*/

        Class<Clue> clueClass = Clue.class;//Clue --> clue  UserClue--->user_clue
        StringBuilder insertSql = new StringBuilder("insert into");
        String tabelName = NameConvertUtils.toSnakeCase(clueClass.getSimpleName());
        insertSql.append(tabelName).append("(");

        Field[] declaredFields = clueClass.getDeclaredFields();
        for (Field declaredField : declaredFields) {
            TableField tableField = declaredField.getAnnotation(TableField.class);
            if (tableField!=null && !tableField.exist()) {
                continue;
            }
            String columnName = NameConvertUtils.toSnakeCase(declaredField.getName());
            insertSql.append(columnName).append(",");
        }
        insertSql.deleteCharAt(insertSql.length()-1);
        insertSql.append(") values(");
        for (Field declaredField : declaredFields) {
            TableField tableField = declaredField.getAnnotation(TableField.class);
            if (tableField!=null && !tableField.exist()) {
                continue;
            }
            String filedName = declaredField.getName();
            insertSql.append("#{").append(filedName).append("},");
        }
        insertSql.deleteCharAt(insertSql.length()-1);
        insertSql.append(")");
        System.out.println(insertSql);



        StringBuilder updateSql = new StringBuilder("update ");
// 1. 转换表名
        String tableName = NameConvertUtils.toSnakeCase(clueClass.getSimpleName());
        updateSql.append(tableName).append(" set ");
        Field[] declaredFields1 = clueClass.getDeclaredFields();
// 2. 遍历字段构建 set 部分
        for (Field declaredField : declaredFields1) {
            // 过滤掉不需要持久化的字段
            TableField tableField = declaredField.getAnnotation(TableField.class);
            if (tableField != null && !tableField.exist()) {
                continue;
            }

            String fieldName = declaredField.getName();
            // 约定：通常 id 不放在 set 中更新，而是作为 where 条件
            if ("id".equals(fieldName)) {
                continue;
            }

            String columnName = NameConvertUtils.toSnakeCase(fieldName);
            // 构建格式：column_name = #{fieldName},
            updateSql.append(columnName).append(" = #{").append(fieldName).append("},");
        }

// 3. 去掉最后一个多余的逗号
        if (updateSql.toString().endsWith(",")) {
            updateSql.deleteCharAt(updateSql.length() - 1);
        }

// 4. 添加 WHERE 子句（通常按 ID 更新）
        updateSql.append(" where id = #{id}");

        System.out.println(updateSql.toString());
    }
 }

