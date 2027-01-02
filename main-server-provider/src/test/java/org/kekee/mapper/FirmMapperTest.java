package org.kekee.mapper;

import org.junit.jupiter.api.Test;
import org.kekee.entity.Firm;
import org.kekee.entity.User;
import org.kekee.service.IFirmService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

/**
 * @author 安详的苦丁茶
 * @date 2020/4/30 14:22
 */

@SpringBootTest
public class FirmMapperTest {

    @Autowired
    private IFirmService iFirmService;

    @Test
    public void list(){
        List<Firm> list= iFirmService.list();
        for (Firm firm : list) {
            System.out.println(firm);
        }
    }
}