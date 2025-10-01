package com.example.examplespring.dataSorrce;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Component
public class DataBase<T> {
    /*
    {
        "users: [
            "vsdvgsbdsdb"; {
                "id": "uuid",
                "name": "string",
                "email": "string",
                "password": "string",
                "role": "ADMIN"
            }
        ],
        "patients": [
            "vsdvgsbdsdb"; {
                "id": "uuid",
                "name": "string",
                "email": "string",
                "phoneNumber": "string"
            }
         ]
    }
     */
    private Map<String, List<Map<UUID, T>>> sources;
    public DataBase(Map<String, List<Map<UUID, T>>> sources) {
        this.sources = sources;
    }

    public Map<String, List<Map<UUID, T>>> getSources() {
        return sources;
    }

    public void setSources(Map<String, List<Map<UUID, T>>> sources) {
        this.sources = sources;
    }

    public void save(String target, UUID id, T data){
        if (!sources.containsKey(target)){
            this.sources.put(target, List.of(Map.of(id, data)));
        }
        else {
            List<Map<UUID, T>> currentList = this.sources.get(target);
            currentList.add(Map.of(id, data));
            this.sources.put(target, currentList);
        }
    }
}
