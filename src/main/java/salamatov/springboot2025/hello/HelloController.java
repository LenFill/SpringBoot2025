package salamatov.springboot2025.hello;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;

@RestController
public class HelloController {
    @GetMapping("/hello")
    public String hello(@RequestParam(value = "name", defaultValue = "World") String name){
        return String.format("Hello %s!", name);
    }

    ArrayList<String> list = null;
    @GetMapping("/update-array")
    public String updateArrayList(@RequestParam(value = "value")String value) {
        String text = "";
        if (list == null) {
            list = new ArrayList<>();
            text = "Лист создан";
        }else{
            list.add(value);
            text = "В лист добавлено значение " + value;
        }
        return text;
    }

    @GetMapping("/show-array")
    public ArrayList<String> showArrayList(){
        return list;
    }

    HashMap<Integer, String> map = null;
    @GetMapping("/update-map")
    public String updateHashMap(@RequestParam(value = "value")String value){
        String text = "";
        if (map == null){
            map = new HashMap<>();
            text = "Создан HashMap";
        }else{
            map.put(map.size(), value);
            text = "В HashMap добавлено значение " + value;
        }
        return text;
    }

    @GetMapping("/show-map")
    public HashMap<Integer, String> showHashMap(){
        return map;
    }

    @GetMapping("/showAllLength")
    public String showAllLength(){
        if (list == null || map == null) {
            return "ArrayList или HashMap не заданы";
        } else{
            return String.format("Длинна Arraylist: %d %nДлинна HashMap: %d ", list.size(), map.size());
        }
    }
}

