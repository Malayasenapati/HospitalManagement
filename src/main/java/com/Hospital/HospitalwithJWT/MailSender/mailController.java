package com.Hospital.HospitalwithJWT.MailSender;

import java.lang.System.Logger;

import org.apache.commons.logging.LogFactory;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Hospital.HospitalwithJWT.Controller.MailEntity;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/mailSender")
@Slf4j
public class mailController {
	
		@Autowired
		mailSender mailSender;
		private static final org.slf4j.Logger log = LoggerFactory.getLogger(mailController.class);
		@PostMapping
		public ResponseEntity<String> sendMailTo(@RequestBody MailEntity mail) {
			String to = mail.getTo();
			String sub = mail.getSubject();
			String body = mail.getBody();
			
			mailSender.sendMail(to, sub, body);
			log.info("Mail got send to Guru");
			return ResponseEntity.ok("Mail Send Successfully");
		}
}
