package com.spring.mvc.orm.controller;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.http.HttpRequest;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpSession;


@Controller
public class FileUpload {

	@RequestMapping("/upload")
	public String upload_page() {
		return "upload";
	}
	
	@RequestMapping(path="/upload",method=RequestMethod.POST)
	public String upload_file(@RequestParam("file") MultipartFile file, Model m, HttpSession session) throws IOException {
		
		System.out.println(file.getOriginalFilename());
		System.out.println(file.getContentType());
		
		List<String> s = List.of("image/png" , "image/jpeg", "image/jpg", "image/jfif", "image/gif");
		
		
		
		try {
			
			if(!s.contains(file.getContentType())) {
				throw new Exception("Please provide valid img");
			}
			
			byte[] bytes = file.getBytes();
			
			ServletContext servletContext = session.getServletContext();
			String path = servletContext.getRealPath("/") + "WEB-INF" + File.separator + "resources" + File.separator + "uploaded_img" + File.separator;
			
			String saved_path = path + file.getOriginalFilename();
			System.out.println(saved_path);
			
			FileOutputStream fs = new FileOutputStream(saved_path);
			fs.write(bytes);
			fs.close();
		
			m.addAttribute("img",file.getOriginalFilename());
			return "img_success";
		}catch (Exception e) {
			m.addAttribute("error",e.getMessage());
			return "img_error";
		}
		
	}
	
}
