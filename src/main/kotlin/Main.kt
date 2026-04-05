package ru.netology

data class Post(
    val id: Int = 0,
    val ownerId: Int = 0,
    val fromId: Int = 0,
    val createdBy: Int? = null,      // nullable
    val date: Int = 0,
    val text: String? = null,        // nullable
    val replyOwnerId: Int? = null,   // nullable
    val replyPostId: Int? = null,    // nullable
    val friendsOnly: Boolean = false,
    val copyright: String? = null,   // nullable
    val postType: String = "post",
    val canPin: Boolean = false,
    val canDelete: Boolean = false,
    val canEdit: Boolean = false,
    val isPinned: Boolean = false,
    val markedAsAds: Boolean = false,
    val isFavorite: Boolean = false,

    val comments: Comments? = null,  // nullable объект
    val likes: Likes? = null         // nullable объект
)

data class Comments(
    val count: Int = 0,
    val canPost: Boolean = true,
    val groupsCanPost: Boolean = true,
    val canClose: Boolean = true,
    val canOpen: Boolean = true
)

data class Likes(
    val count: Int = 0,
    val userLikes: Boolean = false,
    val canLike: Boolean = true,
    val canPublish: Boolean = true
)


object WallService {
    private var posts = emptyArray<Post>()
    private var nextId = 1

    fun add(post: Post): Post {
        val newPost = post.copy(id = nextId++)
        posts += newPost
        return newPost
    }

    fun update(post: Post): Boolean {
        for (i in posts.indices) {
            if (posts[i].id == post.id) {
                posts[i] = post.copy(id = posts[i].id)
                return true
            }
        }
        return false
    }

    fun printPosts() {
        for (post in posts) {
            println(post)
        }
    }

    fun clear() {
        posts = emptyArray()
        nextId = 1
    }
}

fun createPost(
    text: String,
    ownerId: Int = 1,
    fromId: Int = 1
): Post {
    return Post(
        ownerId = ownerId,
        fromId = fromId,
        createdBy = 1,
        date = 123456,
        text = text,
        replyOwnerId = 0,
        replyPostId = 0,
        friendsOnly = false,
        copyright = "default",
        postType = "post",
        canPin = true,
        canDelete = true,
        canEdit = true,
        isPinned = false,
        markedAsAds = false,
        isFavorite = false,
        comments = Comments(count = 0),
        likes = Likes(count = 0)
    )
}

fun main() {
    val post1 = WallService.add(createPost("Hello"))
    val post2 = WallService.add(createPost("Second post"))

    WallService.printPosts()
    println("-----")

    val updatedPost = post1.copy(
        text = "Hello, updated!",
        comments = Comments(count = 10),
        likes = Likes(count = 100)
    )

    val result = WallService.update(updatedPost)
    println("Update success: $result")
    println("-----")

    WallService.printPosts()
}