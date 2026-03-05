package com.config;

import java.io.IOException;

import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.event.EventListener;
 
@Configuration
public class AutoRunWeb {
 
    /**
     * 监听事件（当项目启动后），启动浏览器
     */
    @EventListener({ApplicationReadyEvent.class})
    void applicationReadyEvent() {
        // 需要启动的url
        String url1 = "http://localhost:8080/yx6xt44u26/admin/dist/index.html#/login";
		String url2 = "http://localhost:8080/yx6xt44u26/front/dist/index.html#/index/home";
		//3String url3 = "http://localhost:8080/yx6xt44u26/admin/boo/login.html";
		//4String url4 = "http://localhost:8080/yx6xt44u26/front/index.html#/index/home";
		//5String url5 = "http://localhost:8080/yx6xt44u26/front-pc/dist/index.html#/index/home";
		//6String url6 = "http://localhost:8080/yx6xt44u26/front-pc/index.html#/index/home";
        Runtime runtime = Runtime.getRuntime();
        try {
            // rundll32 url.dll,FileProtocolHandler是Windows系统下用来打开默认浏览器并访问指定URL的命令
            runtime.exec("rundll32 url.dll,FileProtocolHandler " + url1);
			runtime.exec("rundll32 url.dll,FileProtocolHandler " + url2);
			//3runtime.exec("rundll32 url.dll,FileProtocolHandler " + url3);
			//4runtime.exec("rundll32 url.dll,FileProtocolHandler " + url4);
			//5runtime.exec("rundll32 url.dll,FileProtocolHandler " + url5);
			//6runtime.exec("rundll32 url.dll,FileProtocolHandler " + url6);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}



