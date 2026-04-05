package ru.netology

abstract class Attachment {
    abstract val type: String
}

data class Photo(
    val id: Int,
    val ownerId: Int,
    val photo130: String,
    val photo604: String
)

class PhotoAttachment(
    val photo: Photo
) : Attachment() {
    override val type: String = "photo"
}

data class Video(
    val id: Int,
    val ownerId: Int,
    val title: String,
    val duration: Int
)

class VideoAttachment(
    val video: Video
) : Attachment() {
    override val type: String = "video"
}

data class Audio(
    val id: Int,
    val ownerId: Int,
    val artist: String,
    val title: String,
    val duration: Int
)

class AudioAttachment(
    val audio: Audio
) : Attachment() {
    override val type: String = "audio"
}

data class Document(
    val id: Int,
    val ownerId: Int,
    val title: String,
    val size: Int
)

class DocumentAttachment(
    val document: Document
) : Attachment() {
    override val type: String = "doc"
}

data class Link(
    val url: String,
    val title: String
)

class LinkAttachment(
    val link: Link
) : Attachment() {
    override val type: String = "link"
}