package br.com.codeflix.admin.catalogo.domain.category;

import br.com.codeflix.admin.catalogo.domain.exceptions.DomainException;
import br.com.codeflix.admin.catalogo.domain.validation.handler.ThrowsValidationHandler;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

@TestMethodOrder(value = MethodOrderer.OrderAnnotation.class)
class CategoryTest {

    @Test
    @Order(1)
    @DisplayName("Given a valid params when call newCategory then instantiate a Category")
    void givenAValidParams_whenCallNewCategory_thenInstantiateACategory() {
        // arrange
        final var expectedName = "Movies";
        final var expectedDescription = "The most watched category";
        final var expectedIsActive = true;

        // act
        final var actualCategory = Category.newCategory(expectedName, expectedDescription, expectedIsActive);

        // assert
        Assertions.assertNotNull(actualCategory);
        Assertions.assertNotNull(actualCategory.getId());
        Assertions.assertEquals(expectedName, actualCategory.getName());
        Assertions.assertEquals(expectedDescription, actualCategory.getDescription());
        Assertions.assertEquals(expectedIsActive, actualCategory.isActive());
        Assertions.assertNotNull(actualCategory.getCreatedAt());
        Assertions.assertNotNull(actualCategory.getUpdatedAt());
        Assertions.assertNull(actualCategory.getDeletedAt());
    }

    @Test
    @Order(2)
    @DisplayName("Given a invalid null name when call new category and validate then should throw an error")
    void givenAnIvalidNullName_whenCallNewCategoryAndValidate_thenShouldThrowError() {
        // arrange
        final String expectedName = null;
        final var expectedErrorCount = 1;
        final var expectedErrorMessage = "'name' should not be null";
        final var expectedDescription = "The most watched category";
        final var expectedIsActive = true;
        final var validationHandler = new ThrowsValidationHandler();

        // act
        final var actualCategory = Category.newCategory(expectedName, expectedDescription, expectedIsActive);

        // assert
        final var actualException = Assertions.assertThrows(DomainException.class, () -> actualCategory.validate(validationHandler));

        Assertions.assertEquals(expectedErrorCount, actualException.getErrors().size());
        Assertions.assertEquals(expectedErrorMessage, actualException.getErrors().get(0).message());
    }

    @Test
    @Order(3)
    @DisplayName("Given a invalid empty name when call new category and validate then should throw an error")
    void givenAnIvalidEmptyName_whenCallNewCategoryAndValidate_thenShouldThrowError() {
        // arrange
        final var expectedName = " ";
        final var expectedErrorCount = 1;
        final var expectedErrorMessage = "'name' should not be empty";
        final var expectedDescription = "The most watched category";
        final var expectedIsActive = true;
        final var validationHandler = new ThrowsValidationHandler();

        // act
        final var actualCategory = Category.newCategory(expectedName, expectedDescription, expectedIsActive);

        // assert
        final var actualException = Assertions.assertThrows(DomainException.class, () -> actualCategory.validate(validationHandler));

        Assertions.assertEquals(expectedErrorCount, actualException.getErrors().size());
        Assertions.assertEquals(expectedErrorMessage, actualException.getErrors().get(0).message());
    }

    @Test
    @Order(4)
    @DisplayName("Given a invalid name length less than 3 when call new category and validate then should throw an error")
    void givenAnIvalidNameLengthLessThan3_whenCallNewCategoryAndValidate_thenShouldThrowError() {
        // arrange
        final var expectedName = "Fa ";
        final var expectedErrorCount = 1;
        final var expectedErrorMessage = "'name' must be between 3 and 255 characters";
        final var expectedDescription = "The most watched category";
        final var expectedIsActive = true;
        final var validationHandler = new ThrowsValidationHandler();

        // act
        final var actualCategory = Category.newCategory(expectedName, expectedDescription, expectedIsActive);

        // assert
        final var actualException = Assertions.assertThrows(DomainException.class, () -> actualCategory.validate(validationHandler));

        Assertions.assertEquals(expectedErrorCount, actualException.getErrors().size());
        Assertions.assertEquals(expectedErrorMessage, actualException.getErrors().get(0).message());
    }


    @Test
    @Order(5)
    @DisplayName("Given a invalid name length more than 255 when call new category and validate then should throw an error")
    void givenAnIvalidNameLengthMoreThan255_whenCallNewCategoryAndValidate_thenShouldThrowError() {
        // arrange
        final var expectedName = """
                Acima de tudo, é fundamental ressaltar que o desenvolvimento contínuo de distintas formas de atuação
                garante a contribuição de um grupo importante na determinação dos índices pretendidos.
                Acima de tudo, é fundamental ressaltar que o desenvolvimento contínuo de distintas formas de atuação
                garante a contribuição de um grupo importante na determinação dos índices pretendidos.
                """;
        final var expectedErrorCount = 1;
        final var expectedErrorMessage = "'name' must be between 3 and 255 characters";
        final var expectedDescription = "The most watched category";
        final var expectedIsActive = true;
        final var validationHandler = new ThrowsValidationHandler();

        // act
        final var actualCategory = Category.newCategory(expectedName, expectedDescription, expectedIsActive);

        // assert
        final var actualException = Assertions.assertThrows(DomainException.class, () -> actualCategory.validate(validationHandler));

        Assertions.assertEquals(expectedErrorCount, actualException.getErrors().size());
        Assertions.assertEquals(expectedErrorMessage, actualException.getErrors().get(0).message());
    }

    @Test
    @Order(6)
    @DisplayName("Given a empty description params when call newCategory then should not throw")
    void givenAValidEmptyDescritption_whenCallNewCategory_thenShouldNotThrow() {
        // arrange
        final var expectedName = "Movies";
        final var expectedDescription = "";
        final var expectedIsActive = true;
        final var validationHandler = new ThrowsValidationHandler();

        // act
        final var actualCategory = Category.newCategory(expectedName, expectedDescription, expectedIsActive);

        // assert
        Assertions.assertDoesNotThrow(() -> actualCategory.validate(validationHandler));
        Assertions.assertNotNull(actualCategory);
        Assertions.assertNotNull(actualCategory.getId());
        Assertions.assertEquals(expectedName, actualCategory.getName());
        Assertions.assertEquals(expectedDescription, actualCategory.getDescription());
        Assertions.assertEquals(expectedIsActive, actualCategory.isActive());
        Assertions.assertNotNull(actualCategory.getCreatedAt());
        Assertions.assertNotNull(actualCategory.getUpdatedAt());
        Assertions.assertNull(actualCategory.getDeletedAt());
    }

    @Test
    @Order(7)
    @DisplayName("Given a valid params when call newCategory then should not throw")
    void givenAValidFalseIsActive_whenCallNewCategory_thenShouldNotThrow() {
        // arrange
        final var expectedName = "Movies";
        final var expectedDescription = "The most watched category";
        final var expectedIsActive = false;
        final var validationHandler = new ThrowsValidationHandler();

        // act
        final var actualCategory = Category.newCategory(expectedName, expectedDescription, expectedIsActive);

        // assert
        Assertions.assertDoesNotThrow(() -> actualCategory.validate(validationHandler));
        Assertions.assertNotNull(actualCategory);
        Assertions.assertNotNull(actualCategory.getId());
        Assertions.assertEquals(expectedName, actualCategory.getName());
        Assertions.assertEquals(expectedDescription, actualCategory.getDescription());
        Assertions.assertEquals(expectedIsActive, actualCategory.isActive());
        Assertions.assertNotNull(actualCategory.getCreatedAt());
        Assertions.assertNotNull(actualCategory.getUpdatedAt());
        Assertions.assertNotNull(actualCategory.getDeletedAt());
    }

    @Test
    @Order(8)
    @DisplayName("Given a valid active category when call deactivate then return category inactivated")
    void givenAValidActiveCategory_whenCallDeactivate_thenReturnCategoryInactivated() {
        // arrange
        final var expectedName = "Movies";
        final var expectedDescription = "The most watched category";
        final var expectedIsActive = false;
        final var aCategory = Category.newCategory(expectedName, expectedDescription, expectedIsActive);

        final var updatedAt = aCategory.getUpdatedAt();
        Assertions.assertDoesNotThrow(() -> aCategory.validate(new ThrowsValidationHandler()));
        Assertions.assertFalse(aCategory.isActive());
        Assertions.assertNotNull(aCategory.getDeletedAt());

        // act
        final var actualCategory = aCategory.deactivate();

        // assert
        Assertions.assertEquals(aCategory.getId(), actualCategory.getId());
        Assertions.assertEquals(expectedName, actualCategory.getName());
        Assertions.assertEquals(expectedDescription, actualCategory.getDescription());
        Assertions.assertEquals(expectedIsActive, actualCategory.isActive());
        Assertions.assertNotNull(actualCategory.getCreatedAt());
        Assertions.assertTrue(actualCategory.getUpdatedAt().isAfter(updatedAt.minusMillis(1)));
        Assertions.assertNotNull(actualCategory.getDeletedAt());
    }

    @Test
    @Order(9)
    @DisplayName("Given a valid inactive category when call activate then return category activated")
    void givenAValidInactiveCategory_whenCallActivate_thenReturnCategoryActivated() {
        // arrange
        final var expectedName = "Movies";
        final var expectedDescription = "The most watched category";
        final var expectedIsActive = true;
        final var aCategory = Category.newCategory(expectedName, expectedDescription, false);

        Assertions.assertDoesNotThrow(() -> aCategory.validate(new ThrowsValidationHandler()));
        Assertions.assertFalse(aCategory.isActive());
        Assertions.assertNotNull(aCategory.getDeletedAt());

        final var updatedAt = aCategory.getUpdatedAt();

        // act
        final var actualCategory = aCategory.activate();

        // assert
        Assertions.assertEquals(aCategory.getId(), actualCategory.getId());
        Assertions.assertEquals(expectedName, actualCategory.getName());
        Assertions.assertEquals(expectedDescription, actualCategory.getDescription());
        Assertions.assertEquals(expectedIsActive, actualCategory.isActive());
        Assertions.assertNotNull(actualCategory.getCreatedAt());
        Assertions.assertTrue(actualCategory.getUpdatedAt().isAfter(updatedAt.minusMillis(1)));
        Assertions.assertNull(actualCategory.getDeletedAt());
    }

    @Test
    @Order(10)
    @DisplayName("Given a valid category when call update then return category updated")
    void givenAValidCategory_whenCallUpdate_thenReturnCategoryUpadated() {
        // arrange
        final var expectedName = "Movies";
        final var expectedDescription = "The most watched category";
        final var expectedIsActive = true;
        final var aCategory = Category.newCategory("Movie", "Movie Category", false);

        Assertions.assertDoesNotThrow(() -> aCategory.validate(new ThrowsValidationHandler()));
        Assertions.assertFalse(aCategory.isActive());
        Assertions.assertNotNull(aCategory.getDeletedAt());

        final var updatedAt = aCategory.getUpdatedAt();

        // act
        final var actualCategory = aCategory.update(expectedName, expectedDescription, expectedIsActive);

        // assert
        Assertions.assertDoesNotThrow(() -> actualCategory.validate(new ThrowsValidationHandler()));
        Assertions.assertEquals(aCategory.getId(), actualCategory.getId());
        Assertions.assertEquals(expectedName, actualCategory.getName());
        Assertions.assertEquals(expectedDescription, actualCategory.getDescription());
        Assertions.assertEquals(expectedIsActive, actualCategory.isActive());
        Assertions.assertNotNull(actualCategory.getCreatedAt());
        Assertions.assertTrue(actualCategory.getUpdatedAt().isAfter(updatedAt.minusMillis(1)));
        Assertions.assertNull(actualCategory.getDeletedAt());
    }

    @Test
    @Order(11)
    @DisplayName("Given a valid category when call update to incative then return category updated")
    void givenAValidCategory_whenCallUpdateToInactive_thenReturnCategoryUpadated() {
        // arrange
        final var expectedName = "Movies";
        final var expectedDescription = "The most watched category";
        final var expectedIsActive = false;
        final var aCategory = Category.newCategory("Movie", "Movie Category", true);

        final var updatedAt = aCategory.getUpdatedAt();
        Assertions.assertDoesNotThrow(() -> aCategory.validate(new ThrowsValidationHandler()));
        Assertions.assertTrue(aCategory.isActive());
        Assertions.assertNull(aCategory.getDeletedAt());

        // act
        final var actualCategory = aCategory.update(expectedName, expectedDescription, expectedIsActive);

        // assert
        Assertions.assertDoesNotThrow(() -> actualCategory.validate(new ThrowsValidationHandler()));
        Assertions.assertEquals(aCategory.getId(), actualCategory.getId());
        Assertions.assertEquals(expectedName, actualCategory.getName());
        Assertions.assertEquals(expectedDescription, actualCategory.getDescription());
        Assertions.assertEquals(expectedIsActive, actualCategory.isActive());
        Assertions.assertNotNull(actualCategory.getCreatedAt());
        Assertions.assertTrue(actualCategory.getUpdatedAt().isAfter(updatedAt.minusMillis(1)));
        Assertions.assertNotNull(actualCategory.getDeletedAt());
    }

    @Test
    @Order(12)
    @DisplayName("Given a valid category when call update with invalid params then return category updated")
    void givenAValidCategory_whenCallUpdateWithIvalidPArams_thenReturnCategoryUpadated() {
        // arrange
        final String expectedName = null;
        final var expectedDescription = "The most watched category";
        final var expectedIsActive = false;
        final var aCategory = Category.newCategory("Movie", "Movie Category", true);

        final var updatedAt = aCategory.getUpdatedAt();
        Assertions.assertDoesNotThrow(() -> aCategory.validate(new ThrowsValidationHandler()));

        // act
        final var actualCategory = aCategory.update(expectedName, expectedDescription, expectedIsActive);

        // assert
        Assertions.assertEquals(aCategory.getId(), actualCategory.getId());
        Assertions.assertEquals(expectedName, actualCategory.getName());
        Assertions.assertEquals(expectedDescription, actualCategory.getDescription());
        Assertions.assertFalse(actualCategory.isActive());
        Assertions.assertNotNull(actualCategory.getCreatedAt());
        Assertions.assertTrue(actualCategory.getUpdatedAt().isAfter(updatedAt.minusMillis(1)));
        Assertions.assertNotNull(actualCategory.getDeletedAt());
    }
}