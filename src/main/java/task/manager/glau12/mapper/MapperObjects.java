package task.manager.glau12.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MapperObjects {


    @Bean
    public ModelMapper mapper(){
        return new ModelMapper();
    }
}
