// 패키지 선언: 이 클래스가 속한 패키지를 정의
package com.mes.backend;

// 필요한 스프링 웹 관련 어노테이션과 클래스 임포트
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

// @RestController: 해당 클래스를 REST API의 컨트롤러로 지정
// 반환값은 문자열, JSON 등 HTTP 응답 본문으로 직접 전달됨
@RestController
public class TestController {
    
    // @GetMapping("/") : 루트 경로("/")로 들어오는 GET 요청을 처리
    @GetMapping("/")
    public String hello() {
		    // 문자열 "Hello MES!"를 HTTP 응답으로 반환
        return "Hello MES!";
    }
    // @GetMapping("/api/test") : /api/test 경로로 들어오는 GET 요청을 처리
    @GetMapping("/api/test")
    public String test() {
        return "API Test Success!";
    }
    
}