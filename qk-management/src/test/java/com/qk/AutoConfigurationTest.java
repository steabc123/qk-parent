package com.qk;

import com.example.HeaderGenerator;
import com.example.HeaderParser;
import com.example.TokenParser;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class AutoConfigurationTest {
   // @Autowired
   // private TokenParser tokenParser;

  /*  @Autowired
    private HeaderParser headerParser;

    @Test
    public void test(){
       // tokenParser.parse();
        System.out.println(headerParser);
        headerParser.parse();
    }*/
  /*  @Autowired
    private HeaderParser headerParser;
    @Autowired
    private HeaderGenerator headerGenerator;
    @Test
    public void test(){
        System.out.println(headerParser);
        headerParser.parse();
        headerGenerator.generate();
    }*/

    @Autowired
    private TokenParser tokenParser;
    @Autowired
    private HeaderGenerator headerGenerator;
    @Autowired
    private HeaderParser headerParser;
    @Test
    public void test(){
        tokenParser.parse();
        System.out.println(tokenParser);

        System.out.println(headerGenerator);
        headerGenerator.generate();

        headerParser.parse();
        System.out.println(headerParser);
    }



}
