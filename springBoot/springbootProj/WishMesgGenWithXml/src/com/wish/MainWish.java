package com.wish;

import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.wish.sbeans.Generator;

public class MainWish {  //1

	public static void main(String[] args) { //2 jvm
		FileSystemXmlApplicationContext fsxa=
				// IOC container  : spring beans
				new FileSystemXmlApplicationContext("src/com/wish/config/config.xml");
			 Object bean1 = fsxa.getBean("gen");
			 Generator  bean=(Generator)bean1;
			String mesgGen = bean.mesgGen("Anitha");
			System.out.println(mesgGen);
			fsxa.close(); 
	}

}
