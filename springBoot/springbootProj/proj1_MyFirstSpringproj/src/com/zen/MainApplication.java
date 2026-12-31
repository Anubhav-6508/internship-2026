package com.zen;

import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.zen.sbeans.Generator;

public class MainApplication {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FileSystemXmlApplicationContext ctx=new
				FileSystemXmlApplicationContext("src/com/zen/config/appconfig.xml");
		Generator bean = ctx.getBean(Generator.class);
		String mesg = bean.mesg("Aj ");
		System.out.println(mesg);
		ctx.close();

	}

}
