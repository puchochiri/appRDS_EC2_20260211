package org.zerock.apprds_ec2_20260211;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@SpringBootTest
class AppRdsEc220260211ApplicationTests {


  @Autowired
  private DataSource dataSource;
  @Test
  void contextLoads() {
    try(
        Connection connection = dataSource.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement("select now()");
        ResultSet resultSet = preparedStatement.executeQuery();
        ) {
      resultSet.next();

      System.out.println("aws rds ec2 integration test");
      System.out.println(resultSet.getString(1));


    } catch (Exception e){
      e.printStackTrace();

    }
  }

}
