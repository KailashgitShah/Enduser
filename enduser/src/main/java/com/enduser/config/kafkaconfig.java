package com.enduser.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.KafkaListeners;

@Configuration
public class kafkaconfig {

    @KafkaListener(topics=Appconstants.LOCATION_UPDATE_TOPIC,groupId=Appconstants.GROUP_ID)
  public void updatedlocation(String value){
System.out.println(value);
  }
}
