package ru.netology

data class Post(
    val id: Int = 0,
    val ownerId: Int = 0,
    val fromId: Int = 0,
    val createdBy: Int? = null,
    val date: Int = 0,
    val text: String? = null,
    val replyOwnerId: Int? = null,
    val replyPostId: Int? = null,
    val friendsOnly: Boolean = false,
    val copyright: String? = null,
    val postType: String = "post",
    val canPin: Boolean = false,
    val canDelete: Boolean = false,
    val canEdit: Boolean = false,
    val isPinned: Boolean = false,
    val markedAsAds: Boolean = false,
    val isFavorite: Boolean = false,

    val comments: Comments? = null,
    val likes: Likes? = null,

    val attachments: Array<Attachment> = emptyArray()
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
    val post = createPost("Post with attachments").copy(
        attachments = arrayOf(
            PhotoAttachment(
                Photo(1, 1, "url_130", "url_604")
            ),
            VideoAttachment(
                Video(1, 1, "Funny video", 30)
            )
        )
    )

    val added = WallService.add(post)
    println(added)
}