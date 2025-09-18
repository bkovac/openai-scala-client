package io.cequence.openaiscala.domain

import io.cequence.wsclient.domain.EnumValue

object Conversations {

  sealed abstract class ConversationsEndpoint extends EnumValue
  //object ConversationsEndpoint {
  //  //case object `/v1/chat/completions` extends ConversationsEndpoint {
  //  //  override def toString: String = "/v1/chat/completions"
  //  //}
  //  //case object `/v1/embeddings` extends ConversationsEndpoint {
  //  //  override def toString: String = "/v1/embeddings"
  //  //}
  //}

  /**
   * Represents a Conversations object returned by the OpenAI API.
   *
   * @param created_at
   *   Creation timestamp.
   * @param id
   *   Unique ID of the conversation.
   * @param metadata
   *   The metadata.
   * @param object
   *   The object type, which is always "conversation".
   */
  case class Conversation(
    created_at: Int,
    id: String,
    metadata: Map[String, String],
    `object`: String,
  ) {}

  /**
   * Represents a Conversation item-list item's content
   *
   * @param type
   *   Type (likely input text or output text)
   * @param text
   *   Text value of this content
   */
  case class ConversationItemContent(
    `type`: String,
    text: String,
  ) {}

  /**
   * Represents a Conversation item-list item
   *
   * @param id
   *   Unique ID of the conversation.
   * @param type
   *   Type (likely message or reasoning)
   * @param content
   *   The object type, which is always "conversation".
   */
  case class ConversationItem(
    id: String,
    `type`: String,
    content: Option[Seq[ConversationItemContent]],
  ) {}
}
