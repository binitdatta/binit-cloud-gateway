//package com.manh;
//
//import org.junit.jupiter.api.Test;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.test.context.ActiveProfiles;
//
////@SpringBootTest(properties = {
////		"spring.security.oauth2.provider.enabled=false"
////})
//@SpringBootTest(properties = {
//		"spring.autoconfigure.exclude=org.springframework.boot.autoconfigure.security.oauth2.client.servlet.OAuth2ClientAutoConfiguration"
//})
//@ActiveProfiles("test")
//class CloudGatewayMvcApplicationTests {
//
////	@MockBean
////	private org.springframework.security.oauth2.client.OAuth2AuthorizedClientService authorizedClientService;
////
////	@MockBean
////	private org.springframework.security.oauth2.client.OAuth2AuthorizedClientManager authorizedClientManager;
//
//
//	@Test
//	void contextLoads() {
//	}
//
//}

package com.manh;


import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;

//package com.manh;
//
//import org.junit.jupiter.api.Test;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.context.annotation.Import;
//import org.springframework.test.context.ActiveProfiles;
//
//@SpringBootTest(properties = {
//		"spring.autoconfigure.exclude=org.springframework.boot.autoconfigure.security.oauth2.client.servlet.OAuth2ClientAutoConfiguration"
//})
//@ActiveProfiles("test")
////@Import(OAuth2TestBeans.class)  // ✅ Import the test configuration with mock beans
//@Import({NoSecurityTestConfig.class}) // Explicitly import if not picked up via scanning
//class CloudGatewayMvcApplicationTests {
//
//	@Test
//	void contextLoads() {
//	}
//
//}
@SpringBootTest(properties = {
		"spring.autoconfigure.exclude=org.springframework.boot.autoconfigure.security.oauth2.client.servlet.OAuth2ClientAutoConfiguration"
})
@ActiveProfiles("test")
@Import({NoSecurityTestConfig.class, OAuth2TestBeans.class})
class CloudGatewayMvcApplicationTests {

	@Test
	void contextLoads() {
	}
}
