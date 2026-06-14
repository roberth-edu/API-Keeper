package keeper.Keeper;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class keeperControl
{

    @GetMapping("/")
    public String prueba()
    {
        return "hola mundo";
    }
}
