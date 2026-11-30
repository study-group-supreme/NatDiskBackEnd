package org.example.natdiskbackend.pagesTest;

import org.example.natdiskbackend.pages.model.Page;
import org.example.natdiskbackend.pages.model.TextBlock;
import org.example.natdiskbackend.pages.repository.TextBlockRepository;
import org.example.natdiskbackend.pages.service.TextBlockService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.ArgumentMatchers.any;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
public class TextBlockServiceTest {
    @Mock
    TextBlockRepository textBlockRepository;
    @InjectMocks
    TextBlockService textBlockService;


    @Test
    void createTextBlock_createsTextBlock() {
        TextBlock newTextBlock = new TextBlock();
        newTextBlock.setTitle("Test");
        newTextBlock.setText("Test test test");
        newTextBlock.setPage(new Page());

        when(textBlockRepository.save(newTextBlock)).thenReturn(newTextBlock);

        TextBlock result = textBlockService.createTextBlock(newTextBlock);

        assertEquals(newTextBlock, result);
        verify(textBlockRepository).save(newTextBlock);
    }
    @Test
    void createTextBlock_ThrowsIllegalArgumentException_whenTextBlockTextIsNull(){
        TextBlock newTextBlock = new TextBlock();
        newTextBlock.setTitle("Test");
        newTextBlock.setText(null);
        newTextBlock.setPage(new Page());

        assertThrows(IllegalArgumentException.class, () -> textBlockService.createTextBlock(newTextBlock));

    }
    @Test
    void createTextBlock_ThrowsIllegalArgumentException_whenTextBlockTextIsEmpty(){
        TextBlock newTextBlock = new TextBlock();
        newTextBlock.setTitle("Test");
        newTextBlock.setText("");
        newTextBlock.setPage(new Page());

        assertThrows(IllegalArgumentException.class, () -> textBlockService.createTextBlock(newTextBlock));

    }






}
