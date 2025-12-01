package com.bajajfinservtest.qualifier1.Service;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.*;


@Service
public class WebHookService {

    private final RestTemplate restTemplate=new RestTemplate();

    public void sendWebHook(){

        String url="https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

        Map<String,Object>body=new HashMap<>();
        
        body.put("name","Marripalepu Narasimha Rao");
        body.put("regNo", "22BCE9812");
        body.put("email","simha.marripalepu@gmail.com");

        HttpHeaders headers=new HttpHeaders();

        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> requestEntity=new HttpEntity<>(body, headers);

        ResponseEntity<String> response=restTemplate.postForEntity(url, requestEntity,String.class);

        System.out.println("Response: "+response.getBody());

        

        String url2="https://bfhldevapigw.healthrx.co.in/hiring/testWebhook/JAVA";
        String accessToken="eyJhbGciOiJIUzI1NiJ9.eyJyZWdObyI6IjIyQkNFOTgxMiIsIm5hbWUiOiJNYXJyaXBhbGVwdSBOYXJhc2ltaGEgUmFvIiwiZW1haWwiOiJzaW1oYS5tYXJyaXBhbGVwdUBnbWFpbC5jb20iLCJzdWIiOiJ3ZWJob29rLXVzZXIiLCJpYXQiOjE3NjQ1ODc0MTksImV4cCI6MTc2NDU4ODMxOX0.8xuuvoRz5uBytOBspujeSie_tZKa4voT85Wq-wxWTyY";

        Map<String, Object> sqlBody=new HashMap<>();

        String sqlQuery="SELECT d.DEPARTMENT_NAME,e.FIRST_NAME,e.LAST_NAME FROM DEPARTMENT d JOIN EMPLOYEE e ON d.DEPARTMENT_ID = e.DEPARTMENT_ID WHERE e.EMP_ID IN (SELECT EMP_ID FROM PAYMENTS WHERE AMOUNT > 70000);";

        sqlBody.put("finalQuery", sqlQuery);

        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", accessToken);

        requestEntity=new HttpEntity<>(sqlBody,headers);
        
        response=restTemplate.postForEntity(url2, requestEntity,String.class);

        System.out.println("Response: "+response.getBody());

    }
}
