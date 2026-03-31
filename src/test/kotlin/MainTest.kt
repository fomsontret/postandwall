import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import ru.netology.Post
import ru.netology.WallService


class MainTest {

    @Before
    fun clearBeforeTest() {
        WallService.clear()
    }

    @Test
    fun addAssignsId() {
        val post = WallService.add(Post(text = "Test post"))
        assertTrue(post.id != 0)
    }

    @Test
    fun updateExistingReturnsTrue() {
        val addedPost = WallService.add(Post(text = "Original"))
        val update = Post(id = addedPost.id, text = "Updated")
        val result = WallService.update(update)
        assertTrue(result)
    }

    @Test
    fun updateNonExistingReturnsFalse() {
        WallService.add(Post(text = "Only post"))
        val update = Post(id = 999, text = "Won't work")
        val result = WallService.update(update)
        assertFalse(result)
    }
}