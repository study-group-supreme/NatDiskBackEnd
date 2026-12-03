package org.example.natdiskbackend.pagesTest;

import jakarta.persistence.EntityNotFoundException;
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

import java.util.Optional;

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
    void createTextBlock_ThrowsIllegalArgumentException_whenTextBlockTextIsNull() {
        TextBlock newTextBlock = new TextBlock();
        newTextBlock.setTitle("Test");
        newTextBlock.setText(null);
        newTextBlock.setPage(new Page());

        assertThrows(IllegalArgumentException.class, () -> textBlockService.createTextBlock(newTextBlock));

    }

    @Test
    void createTextBlock_ThrowsIllegalArgumentException_whenTextBlockTextIsEmpty() {
        TextBlock newTextBlock = new TextBlock();
        newTextBlock.setTitle("Test");
        newTextBlock.setText("");
        newTextBlock.setPage(new Page());

        assertThrows(IllegalArgumentException.class, () -> textBlockService.createTextBlock(newTextBlock));
    }

    @Test
    void createTextBlock_ThrowsIllegalArgumentException_whenTextBlockTextIsBlank() {
        TextBlock newTextBlock = new TextBlock();
        newTextBlock.setTitle("Test");
        newTextBlock.setText("   ");
        newTextBlock.setPage(new Page());

        assertThrows(IllegalArgumentException.class, () -> textBlockService.createTextBlock(newTextBlock));
    }

    @Test
    void updateTextBlock_ShouldUpdateTextBlock() {
        TextBlock textBlockToBeUpdated = new TextBlock();
        textBlockToBeUpdated.setText("test");
        textBlockToBeUpdated.setPage(new Page());
        textBlockToBeUpdated.setTitle("test123");

        when(textBlockRepository.findById(1)).thenReturn(Optional.of(textBlockToBeUpdated));
        when(textBlockRepository.save(textBlockToBeUpdated)).thenReturn(textBlockToBeUpdated);

        TextBlock updated = new TextBlock();
        updated.setTitle("123");
        updated.setText("123");

        TextBlock result = textBlockService.updateTextBlock(1, updated);

        assertEquals("123", result.getTitle());
        verify(textBlockRepository).save(textBlockToBeUpdated);
    }

    @Test
    void deleteTextBlock_ShouldDeleteTextBlock() {
        TextBlock textBlockToBeDeleted = new TextBlock();
        textBlockToBeDeleted.setText("123");
        textBlockToBeDeleted.setTitle("123");
        textBlockToBeDeleted.setPage(new Page());

        when(textBlockRepository.findById(1)).thenReturn(Optional.of(textBlockToBeDeleted));
        textBlockService.deleteTextblockByTextBlockId(1);
        verify(textBlockRepository).findById(1);
        verify(textBlockRepository).delete(textBlockToBeDeleted);
    }

    @Test
    void updateTextBlock_ThrowsIllegalArgumentException_whenTextIsNull() {
        TextBlock textBlockToBeUpdated = new TextBlock();
        textBlockToBeUpdated.setTitle("Test");
        textBlockToBeUpdated.setText(null);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> textBlockService.updateTextBlock(1, textBlockToBeUpdated));

        assertEquals("Textblock must contain text", exception.getMessage());

    }

    @Test
    void updateTextBlock_ThrowsIllegalArgumentException_whenTextIsBlank() {
        TextBlock textBlockToBeUpdated = new TextBlock();
        textBlockToBeUpdated.setTitle("Test");
        textBlockToBeUpdated.setText("  ");

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> textBlockService.updateTextBlock(1, textBlockToBeUpdated));

        assertEquals("Textblock must contain text", exception.getMessage());

    }

    @Test
    void updateTextBlock_ThrowsEntityNotFoundException_whenTextBlockDoesNotExist() {
        TextBlock textBlockToBeUpdated = new TextBlock();
        textBlockToBeUpdated.setTitle("Test");
        textBlockToBeUpdated.setText("Vi tester");

        when(textBlockRepository.findById(1)).thenReturn(Optional.empty());

        EntityNotFoundException exception = assertThrows(EntityNotFoundException.class,
                () -> textBlockService.updateTextBlock(1, textBlockToBeUpdated));

        assertEquals("TextBlock does not exist", exception.getMessage());

        verify(textBlockRepository, never()).save(any());

    }


}
