package hello.hello_spring.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
public class HelloController {


    //@GetMapping("/chart_Column_3D")
    @GetMapping("/api/chart11/Column_3D")
    //public String chart_Column_3D() {
        //return "redirect:/Samples/Column_3D.html";
    public List<Map<String, Object>> getColumn3DData() {
        List<Map<String, Object>> chartData = new ArrayList<>();
        chartData.add(Map.of("Country", "South<br>Sudan", "GDP", 20));
        chartData.add(Map.of("Country", "Libya", "GDP", 30));
        chartData.add(Map.of("Country", "Sierra<br>Leone", "GDP", 51.2));
        chartData.add(Map.of("Country", "Mongolia", "GDP", 44.5));
        chartData.add(Map.of("Country", "Paraguay", "GDP", 62.35));
        chartData.add(Map.of("Country", "Timor<br>Leste", "GDP", 84.46));
        chartData.add(Map.of("Country", "Iraq", "GDP", 48.9));
        chartData.add(Map.of("Country", "Panama", "GDP", 38));
        chartData.add(Map.of("Country", "Gambia", "GDP", 60.5));
        chartData.add(Map.of("Country", "Mozam-<br>bique", "GDP", 40.1));
        return chartData;
    }

    /*
    @GetMapping("/api/chart/Column_3D")
    public List<Map<String, Object>> getColumn3DData() {
        List<Map<String, Object>> chartData = new ArrayList<>();
        chartData.add(Map.of("Country", "South<br>Sudan", "GDP", 20));
        chartData.add(Map.of("Country", "Libya", "GDP", 30));
        chartData.add(Map.of("Country", "Sierra<br>Leone", "GDP", 51.2));
        chartData.add(Map.of("Country", "Mongolia", "GDP", 44.5));
        chartData.add(Map.of("Country", "Paraguay", "GDP", 62.35));
        chartData.add(Map.of("Country", "Timor<br>Leste", "GDP", 84.46));
        chartData.add(Map.of("Country", "Iraq", "GDP", 48.9));
        chartData.add(Map.of("Country", "Panama", "GDP", 38));
        chartData.add(Map.of("Country", "Gambia", "GDP", 60.5));
        chartData.add(Map.of("Country", "Mozam-<br>bique", "GDP", 40.1));
        return chartData;
    }*/




    @GetMapping("hello-static")
    public String hello_static(Model model) {
        model.addAttribute("data","컨트롤러 static");
        return "hello";
    }


    @GetMapping("hello")
    public String hello(Model model) {
        model.addAttribute("data","어수천 사기끈 ");
        return "hello";
    }

    @GetMapping("hello-mvc")
    public String helloMvc(@RequestParam(value = "name" , required = true ) String name, Model model) {

        model.addAttribute("name",name);
        return "hell-template";
    }

    @GetMapping("hello-string")
    @ResponseBody
    public String helloString(@RequestParam("name") String name) {

        return "hello " + name;
    }



    @GetMapping("hello-api")
    @ResponseBody
    public Hello helloApi(@RequestParam("name") String name){
        Hello hello = new Hello();
        hello.setName(name);
        return hello;
    }

    static class Hello {
        private String name;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }

}
