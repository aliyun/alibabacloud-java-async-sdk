// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ons20190214;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.ons20190214.models.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;

import java.util.concurrent.CompletableFuture;

public interface AsyncClient extends SdkAutoCloseable {

    static DefaultAsyncClientBuilder builder() {
        return new DefaultAsyncClientBuilder();
    }

    static AsyncClient create() {
        return builder().build();
    }

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: OpenAPI operations provided by Alibaba Cloud are management and control operations used to manage and query resources of Alibaba Cloud services. Integrate these operations only into management and control links. Do not rely on OpenAPI operations in core data links for message sending and receiving. Otherwise, risks may occur in the links.</notice>
     * When you call the <strong>ListTagResources</strong> operation, you must specify at least one of the tag key <strong>Tag.N.Key</strong> and the resource ID <strong>ResourceId.N</strong>. You can query all tags of a resource, or query tag values and the resources bound to the tags based on a specified tag key.</p>
     * </blockquote>
     * <ul>
     * <li>If you specify the tag key <strong>Tag.N.Key</strong>, you can query the tag value <strong>Tag.N.Value</strong> and the resource ID <strong>ResourceId.N</strong> bound to the tag.</li>
     * <li>If you specify the resource ID <strong>ResourceId.N</strong>, you can query all tag information of the specified resource, including the tag key <strong>Tag.N.Key</strong> and the tag value <strong>Tag.N.Value</strong>.</li>
     * </ul>
     * 
     * @param request the request parameters of ListTagResources  ListTagResourcesRequest
     * @return ListTagResourcesResponse
     */
    CompletableFuture<ListTagResourcesResponse> listTagResources(ListTagResourcesRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: OpenAPI operations provided by Alibaba Cloud are management and control API operations used to manage and query resources of Alibaba Cloud services. Integrate these API operations only into management and control links. Do not rely on OpenAPI operations in the core data links for message sending and receiving. Otherwise, risks may occur in the links. You can query the message consumption backlog when you need to monitor the consumption progress of a group ID in a production environment. This helps you roughly estimate the message consumption and delay. You can query the message consumption backlog of all topics to which the group ID subscribes, as well as the message consumption backlog of each topic.</p>
     * </blockquote>
     * 
     * @param request the request parameters of OnsConsumerAccumulate  OnsConsumerAccumulateRequest
     * @return OnsConsumerAccumulateResponse
     */
    CompletableFuture<OnsConsumerAccumulateResponse> onsConsumerAccumulate(OnsConsumerAccumulateRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: Alibaba Cloud OpenAPI operations are management API operations used to manage and query resources of Alibaba Cloud services. Integrate these operations only into management links. Do not rely on OpenAPI operations in the core data link for message sending and receiving. Otherwise, risks may occur in the link.
     * This operation is typically used to obtain the connection information of clients under a specified group ID when consumption exceptions occur. You can view the consumer status to preliminarily diagnose the cause.</p>
     * </blockquote>
     * 
     * @param request the request parameters of OnsConsumerGetConnection  OnsConsumerGetConnectionRequest
     * @return OnsConsumerGetConnectionResponse
     */
    CompletableFuture<OnsConsumerGetConnectionResponse> onsConsumerGetConnection(OnsConsumerGetConnectionRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: Alibaba Cloud OpenAPI operations are management APIs used to manage and query resources of Alibaba Cloud services. We recommend that you integrate them only into management workflows. Do not rely on OpenAPI operations in core data workflows for message sending and receiving. Otherwise, risks may occur in the workflows.</notice>
     * This operation is typically used to clear accumulated messages or trace back consumption. The following two clearing methods are available:</p>
     * </blockquote>
     * <ul>
     * <li>Clear all messages.</li>
     * <li>Reset the consumption offset to a specified time.</li>
     * </ul>
     * 
     * @param request the request parameters of OnsConsumerResetOffset  OnsConsumerResetOffsetRequest
     * @return OnsConsumerResetOffsetResponse
     */
    CompletableFuture<OnsConsumerResetOffsetResponse> onsConsumerResetOffset(OnsConsumerResetOffsetRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: OpenAPI operations provided by Alibaba Cloud are management and control API operations used to manage and query resources of Alibaba Cloud services. Integrate these API operations only into management and control links. Do not rely on OpenAPI operations in core data links for message sending and receiving. Otherwise, risks may occur in the links.</notice></p>
     * </blockquote>
     * <ul>
     * <li>This operation is typically used to troubleshoot consumption exceptions after a rough check of message accumulation and client online status. You can use the returned results to check whether the subscription relationships of the specified group ID are consistent, whether load balancing is normal, and obtain the Jstack information of online clients.</li>
     * <li>This operation calls a large number of backend API operations to aggregate data. Therefore, the query speed is slow. Do not call this operation frequently.</li>
     * </ul>
     * 
     * @param request the request parameters of OnsConsumerStatus  OnsConsumerStatusRequest
     * @return OnsConsumerStatusResponse
     */
    CompletableFuture<OnsConsumerStatusResponse> onsConsumerStatus(OnsConsumerStatusRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: Alibaba Cloud OpenAPI operations are management and control APIs used to manage and query resources of Alibaba Cloud services. Integrate them only into management and control workflows. Do not rely on OpenAPI operations in the core data link for message sending and receiving. Otherwise, risks may occur in the workflows.
     * You can call this operation to query the time when the earliest and latest messages of a topic are stored on the current server, and the time when the consumer last consumed messages. This operation is generally used to display an overview of the consumption progress and is used together with the <strong>OnsConsumerAccumulate</strong> operation.</p>
     * </blockquote>
     * 
     * @param request the request parameters of OnsConsumerTimeSpan  OnsConsumerTimeSpanRequest
     * @return OnsConsumerTimeSpanResponse
     */
    CompletableFuture<OnsConsumerTimeSpanResponse> onsConsumerTimeSpan(OnsConsumerTimeSpanRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: OpenAPI operations provided by Alibaba Cloud are management API operations used to manage and query resources of Alibaba Cloud services. Integrate these operations only into the management link. Do not rely on OpenAPI operations in the core data link for sending and receiving messages. Otherwise, risks may occur in the link.
     * Querying a dead-letter message by message ID is an exact query. You can obtain the message ID required for the query from the SendResult returned after a message is successfully sent, or from a batch query operation. The queried information includes property fields of the dead-letter message, such as the storage time, message body, key, and tag.</p>
     * </blockquote>
     * 
     * @param request the request parameters of OnsDLQMessageGetById  OnsDLQMessageGetByIdRequest
     * @return OnsDLQMessageGetByIdResponse
     */
    CompletableFuture<OnsDLQMessageGetByIdResponse> onsDLQMessageGetById(OnsDLQMessageGetByIdRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: OpenAPI operations provided by Alibaba Cloud are management API operations used to manage and query resources of Alibaba Cloud services. We recommend that you integrate these operations only into management workflows. Do not rely on OpenAPI operations in the core data link for message sending and receiving. Otherwise, risks may occur in the workflows.</p>
     * </blockquote>
     * <ul>
     * <li>Querying dead-letter messages by consumer group ID is a range query. Paged query results are displayed to the caller in a paginated manner. This method is applicable only to scenarios where no message ID is specified as a search condition.</li>
     * <li>When you query dead-letter messages by consumer group ID, minimize paged query time range. Otherwise, too many messages may be matched, which makes troubleshooting difficult. The call procedure is as follows:<ol>
     * <li>Specify the consumer group ID, start time, end time, and number of messages per page to perform a paginated query. If messages exist, the messages on the first page, total number of pages, and query task ID are returned by default.</li>
     * <li>Use paged query task ID returned in the result to retrieve subsequent messages. When you retrieve subsequent messages, specify paged query task ID and the current page number. The start time, end time, and number of messages per page that you specify do not take effect. The parameter values specified in the first query are used by default.</li>
     * </ol>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of OnsDLQMessagePageQueryByGroupId  OnsDLQMessagePageQueryByGroupIdRequest
     * @return OnsDLQMessagePageQueryByGroupIdResponse
     */
    CompletableFuture<OnsDLQMessagePageQueryByGroupIdResponse> onsDLQMessagePageQueryByGroupId(OnsDLQMessagePageQueryByGroupIdRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: OpenAPI operations provided by Alibaba Cloud are management API operations used to manage and query resources of Alibaba Cloud services. Integrate these API operations only into management workflows. Do not rely on OpenAPI operations in core data flows for message sending and receiving. Otherwise, risks may occur in the flows.</p>
     * </blockquote>
     * <ul>
     * <li>A dead-letter message has reached the maximum retry limit. If the message fails to be consumed again after it is resent, the number of messages with the same message ID in the dead-letter queue will increase by one. You can view the result on the query page of the dead-letter queue in the console or through a management API operation. You can determine the number of consecutive consumption failures after resending based on the number of occurrences of messages with the same message ID.</li>
     * <li>A dead-letter message is a message that still fails to be consumed even after retries. This usually indicates that an issue may exist in the consumption logic. Therefore, identify the cause of multiple consumption failures before you invoke this operation to resend the message.</li>
     * <li>Currently, ApsaraMQ for RocketMQ does not manage the status of dead-letter message resending. Messages that are successfully consumed after being resent are not removed from the dead-letter queue. You must manage and determine whether a message needs to be resent. Avoid unnecessary resending to prevent duplicate consumption.</li>
     * </ul>
     * 
     * @param request the request parameters of OnsDLQMessageResendById  OnsDLQMessageResendByIdRequest
     * @return OnsDLQMessageResendByIdResponse
     */
    CompletableFuture<OnsDLQMessageResendByIdResponse> onsDLQMessageResendById(OnsDLQMessageResendByIdRequest request);

    /**
     * <b>description</b> :
     * <p><notice>The OpenAPI operations provided by Alibaba Cloud are management APIs used to manage and query resources of Alibaba Cloud services. Integrate these APIs only into management and control links. Do not rely on OpenAPI operations in the core data link for sending and receiving messages. Otherwise, risks may occur in the link.</notice></p>
     * 
     * @param request the request parameters of OnsGroupConsumerUpdate  OnsGroupConsumerUpdateRequest
     * @return OnsGroupConsumerUpdateResponse
     */
    CompletableFuture<OnsGroupConsumerUpdateResponse> onsGroupConsumerUpdate(OnsGroupConsumerUpdateRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: Alibaba Cloud OpenAPI is a management API. You can use it to manage and query Alibaba Cloud service resources. Integrate this API for management purposes only. Do not use this API for core data links to send and receive messages because this can introduce security threats.This operation is typically used to create a new group for deploying new applications or implementing business logic.</p>
     * </blockquote>
     * 
     * @param request the request parameters of OnsGroupCreate  OnsGroupCreateRequest
     * @return OnsGroupCreateResponse
     */
    CompletableFuture<OnsGroupCreateResponse> onsGroupCreate(OnsGroupCreateRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: </p>
     * </blockquote>
     * <ul>
     * <li>Alibaba Cloud OpenAPI operations are management APIs used to manage and query resources of Alibaba Cloud services. Integrate them only into management and control workflows. Do not use OpenAPI operations in the core data link for message sending and receiving. Otherwise, the data link may be exposed to risks.</li>
     * <li>After a group is deleted, consumer instances identified by the group ID immediately stop accepting messages. Invoke this operation with caution.
     * This operation is typically used in resource revocation scenarios such as taking applications offline. When a group is deleted, the system performs resource revocation in the background, which is a slow process. Therefore, do not recreate the group immediately after deletion. If the deletion fails, handle the fault based on the error code.</li>
     * </ul>
     * 
     * @param request the request parameters of OnsGroupDelete  OnsGroupDeleteRequest
     * @return OnsGroupDeleteResponse
     */
    CompletableFuture<OnsGroupDeleteResponse> onsGroupDelete(OnsGroupDeleteRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: OpenAPI operations provided by Alibaba Cloud are management API operations used to manage and query resources of Alibaba Cloud services. We recommend that you integrate these operations only into management workflows. Do not rely on OpenAPI operations in core data links for message sending and receiving. Otherwise, risks may occur in the workflows.</p>
     * </blockquote>
     * 
     * @param request the request parameters of OnsGroupList  OnsGroupListRequest
     * @return OnsGroupListResponse
     */
    CompletableFuture<OnsGroupListResponse> onsGroupList(OnsGroupListRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: OpenAPI operations provided by Alibaba Cloud are management and control APIs used to manage and query resources of Alibaba Cloud services. Integrate these APIs only into management and control workflows. Do not rely on OpenAPI operations in the core data link for message sending and receiving. Otherwise, risks may be introduced to the workflows.</p>
     * </blockquote>
     * 
     * @param request the request parameters of OnsGroupSubDetail  OnsGroupSubDetailRequest
     * @return OnsGroupSubDetailResponse
     */
    CompletableFuture<OnsGroupSubDetailResponse> onsGroupSubDetail(OnsGroupSubDetailRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: OpenAPI operations provided by Alibaba Cloud are management API operations used to manage and query resources of Alibaba Cloud services. Integrate these operations only into management workflows. Do not rely on OpenAPI operations in the core data link for sending and receiving messages. Otherwise, risks may occur in the workflows.</notice>
     * Clients must connect to ApsaraMQ for RocketMQ through endpoints to send and receive messages. You can invoke this operation to query the endpoints of an instance.</p>
     * </blockquote>
     * 
     * @param request the request parameters of OnsInstanceBaseInfo  OnsInstanceBaseInfoRequest
     * @return OnsInstanceBaseInfoResponse
     */
    CompletableFuture<OnsInstanceBaseInfoResponse> onsInstanceBaseInfo(OnsInstanceBaseInfoRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: Alibaba Cloud OpenAPI is a management API. You can use it to manage and query Alibaba Cloud service resources. Integrate OpenAPI for management purposes only. Do not use OpenAPI for core data links that send and receive messages because this can introduce security threats to your data links. An instance is a virtual machine resource for ApsaraMQ for RocketMQ that stores topic and group information. This operation is typically used to create a service resource when you publish a new service.
     * This operation supports only the creation of standard instances. It does not support Platinum instances. The ApsaraMQ for RocketMQ console supports the creation of both standard and Platinum instances. For more information, see <a href="https://help.aliyun.com/document_detail/200153.html">Instance management</a>.</p>
     * </blockquote>
     * 
     * @param request the request parameters of OnsInstanceCreate  OnsInstanceCreateRequest
     * @return OnsInstanceCreateResponse
     */
    CompletableFuture<OnsInstanceCreateResponse> onsInstanceCreate(OnsInstanceCreateRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: 
     * The OpenAPI provided by Alibaba Cloud is a management API. Use this API only to manage and query resources of Alibaba Cloud services. Do not use OpenAPI for core data links that send and receive messages because this can pose a threat to your data links.</p>
     * </blockquote>
     * <ul>
     * <li>This operation is typically used to revoke resources when you unpublish an application. You can delete an instance only if it does not contain any topics or groups.</li>
     * <li>After an instance is deleted, it cannot be recovered. Call this operation with caution.</li>
     * </ul>
     * 
     * @param request the request parameters of OnsInstanceDelete  OnsInstanceDeleteRequest
     * @return OnsInstanceDeleteResponse
     */
    CompletableFuture<OnsInstanceDeleteResponse> onsInstanceDelete(OnsInstanceDeleteRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: OpenAPI operations provided by Alibaba Cloud are management APIs used to manage and query resources of Alibaba Cloud services. Integrate these APIs only into management workflows. Do not rely on OpenAPI operations in the core data link for message sending and receiving. Otherwise, risks may occur in the link.</p>
     * </blockquote>
     * 
     * @param request the request parameters of OnsInstanceInServiceList  OnsInstanceInServiceListRequest
     * @return OnsInstanceInServiceListResponse
     */
    CompletableFuture<OnsInstanceInServiceListResponse> onsInstanceInServiceList(OnsInstanceInServiceListRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: 
     * The OpenAPI provided by Alibaba Cloud is a management API. You can use this API to manage and query resources for Alibaba Cloud services. Integrate OpenAPI for management purposes only. Do not use OpenAPI for core data links that send or receive messages. This helps prevent potential threats to your data links.</p>
     * </blockquote>
     * 
     * @param request the request parameters of OnsInstanceUpdate  OnsInstanceUpdateRequest
     * @return OnsInstanceUpdateResponse
     */
    CompletableFuture<OnsInstanceUpdateResponse> onsInstanceUpdate(OnsInstanceUpdateRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: 
     * Alibaba Cloud OpenAPI is a control-plane API. You can use it to manage and query Alibaba Cloud service resources. Do not use OpenAPI for core data links that send and receive messages because this can create threats to your data links.</p>
     * </blockquote>
     * 
     * @param request the request parameters of OnsMessageDetail  OnsMessageDetailRequest
     * @return OnsMessageDetailResponse
     */
    CompletableFuture<OnsMessageDetailResponse> onsMessageDetail(OnsMessageDetailRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: 
     * The OpenAPI provided by Alibaba Cloud is a management API. You can use it to manage and query resources of Alibaba Cloud services. We recommend that you integrate this API only into management data links. Do not use this API for core data links that send and receive messages. This can introduce security threats to your data links.</p>
     * </blockquote>
     * <ul>
     * <li>This operation performs a fuzzy query for messages based on a message key. Because a message key is not always unique, the query may return multiple messages.</li>
     * <li>You can use this operation when you cannot obtain a message ID. In this scenario, follow these steps:<ol>
     * <li>Call this operation to perform a fuzzy query and obtain a list of message IDs.</li>
     * <li>Call the <strong>OnsMessageGetByMsgId</strong> operation to perform a term query. For more information about the <strong>OnsMessageGetByMsgId</strong> operation, see <a href="https://help.aliyun.com/document_detail/29607.html">OnsMessageGetByMsgId</a>.</li>
     * </ol>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of OnsMessageGetByKey  OnsMessageGetByKeyRequest
     * @return OnsMessageGetByKeyResponse
     */
    CompletableFuture<OnsMessageGetByKeyResponse> onsMessageGetByKey(OnsMessageGetByKeyRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>API operations provided by Alibaba Cloud are used to manage and query resources of Alibaba Cloud services. We recommend that you integrate these API operations only in management systems. Do not use these API operations in the core system of messaging services. Otherwise, system risks may occur.</p>
     * </blockquote>
     * <ul>
     * <li>If a message is not consumed as expected, you can call this operation to query the information about the message for troubleshooting.</li>
     * <li>This operation uses the exact match method to query a message based on the message ID. You can obtain the message ID from the SendResult parameter that is returned after the message is sent. You must store the returned information after each message is sent. The queried information about a message includes the point in time when the message was sent, the broker on which the message is stored, and the attributes of the message such as the message key and tag.</li>
     * </ul>
     * 
     * @param request the request parameters of OnsMessageGetByMsgId  OnsMessageGetByMsgIdRequest
     * @return OnsMessageGetByMsgIdResponse
     */
    CompletableFuture<OnsMessageGetByMsgIdResponse> onsMessageGetByMsgId(OnsMessageGetByMsgIdRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>API operations provided by Alibaba Cloud are used to manage and query resources of Alibaba Cloud services. We recommend that you integrate these API operations only in management systems. Do not use these API operations in the core system of messaging services. Otherwise, system risks may occur.</p>
     * </blockquote>
     * <ul>
     * <li>If you do not know the ID or key of a message that you want to query, you can call this operation to query all messages that are stored in the topic within a specified time range. The results are displayed by page.</li>
     * <li>We recommend that you specify a short time range to query messages. If you specify a long time range, a large number of messages are returned. In this case, you cannot find the message that you want to query in an efficient manner. You can perform the following steps to query messages:<ol>
     * <li>Perform a paged query by specifying the topic, start time, end time, and number of entries to return on each page. If the topic contains messages, the information about the messages on the first page, total number of pages, and task ID are returned by default.</li>
     * <li>Specify the task ID and a page number to call this operation again to query the messages on the specified page. The BeginTime, EndTime, and PageSize parameters do not take effect. By default, the system uses the values of these parameters that you specified in the request when you created the specified query task.</li>
     * </ol>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of OnsMessagePageQueryByTopic  OnsMessagePageQueryByTopicRequest
     * @return OnsMessagePageQueryByTopicResponse
     */
    CompletableFuture<OnsMessagePageQueryByTopicResponse> onsMessagePageQueryByTopic(OnsMessagePageQueryByTopicRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: Alibaba Cloud OpenAPI is a control plane API that you can use to manage and query resources of Alibaba Cloud services. Integrate OpenAPI only on the control plane. Do not use OpenAPI for the core data link for sending and receiving messages. This practice introduces security threats to your data link.
     * This operation is primarily used for testing message consumption. The operation retrieves the body of a specified message based on its message ID, re-encapsulates the message body, and then pushes the message to a consumer. The resent message has the same content as the original message, but it is a new message with a different message ID.</p>
     * </blockquote>
     * 
     * @param request the request parameters of OnsMessagePush  OnsMessagePushRequest
     * @return OnsMessagePushResponse
     */
    CompletableFuture<OnsMessagePushResponse> onsMessagePush(OnsMessagePushRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: 
     * Alibaba Cloud OpenAPI is a management API used to manage and query the resources of Alibaba Cloud services. Integrate this API for management purposes only. Do not use this API for core data links that send and receive messages. This can introduce threats to your data links.</p>
     * </blockquote>
     * <ul>
     * <li>You can use this operation to check the consumption status of a message for preliminary troubleshooting when a consumption exception occurs.</li>
     * <li>This operation is based on the internal offset mechanism of ApsaraMQ for RocketMQ. The results are reliable in most scenarios. However, if you reset offsets or purge messages, the results may be inaccurate.</li>
     * </ul>
     * 
     * @param request the request parameters of OnsMessageTrace  OnsMessageTraceRequest
     * @return OnsMessageTraceResponse
     */
    CompletableFuture<OnsMessageTraceResponse> onsMessageTrace(OnsMessageTraceRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: Alibaba Cloud OpenAPI is a control plane API that is used to manage and query resources for Alibaba Cloud services. Integrate this API only on the control plane. Do not use OpenAPI for core data links that send and receive messages. This can introduce security threats to your data links.
     * When you use a software development kit (SDK) to connect to ApsaraMQ for RocketMQ and perform control operations, you must specify information for two regions. The information for the second region is obtained by calling the OnsRegionList operation. The scenarios are as follows:</p>
     * </blockquote>
     * <ul>
     * <li>Connect your application to the ApsaraMQ for RocketMQ service: Select the nearest API Gateway endpoint based on the deployment region of your application and enter the corresponding <strong>regionId</strong>. This <strong>regionId</strong> is used only to connect to the Alibaba Cloud OpenAPI gateway. ApsaraMQ for RocketMQ provides API services through the Alibaba Cloud OpenAPI platform (POP).</li>
     * <li>Connect to the region for control operations: Specify the region where you want to manage ApsaraMQ for RocketMQ resources and enter the ID for that region. You can obtain this region ID by calling the <strong>OnsRegionList</strong> operation.</li>
     * </ul>
     * 
     * @param request the request parameters of OnsRegionList  OnsRegionListRequest
     * @return OnsRegionListResponse
     */
    CompletableFuture<OnsRegionListResponse> onsRegionList(OnsRegionListRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: Alibaba Cloud OpenAPI is a management API. You can use it to manage and query Alibaba Cloud resources. Integrate OpenAPI for management purposes only. Do not use it for core data links that send and receive messages because this can threaten the security of your data links.
     * You can call this operation to create a topic for a new application or business extension.</p>
     * </blockquote>
     * 
     * @param request the request parameters of OnsTopicCreate  OnsTopicCreateRequest
     * @return OnsTopicCreateResponse
     */
    CompletableFuture<OnsTopicCreateResponse> onsTopicCreate(OnsTopicCreateRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: 
     * \- Alibaba Cloud OpenAPI is a control plane API used to manage and query resources of Alibaba Cloud services. Integrate this API only on the control plane. Do not use OpenAPI in the core data link for sending and receiving messages. This can create threats to your data link.
     * \- Deleting a topic also deletes all of its subscription relationships. Call this operation with caution.
     * This operation is typically used for resource revocation, such as when an application is unpublished.
     * When a topic is deleted, its resources are revoked in the background. This process is slow. Do not immediately recreate a topic after deleting it. If the deletion fails, handle the error based on the error code.</p>
     * </blockquote>
     * 
     * @param request the request parameters of OnsTopicDelete  OnsTopicDeleteRequest
     * @return OnsTopicDeleteResponse
     */
    CompletableFuture<OnsTopicDeleteResponse> onsTopicDelete(OnsTopicDeleteRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: OpenAPI operations provided by Alibaba Cloud are management API operations used to manage and query resources of Alibaba Cloud services. We recommend that you integrate these operations only into management workflows. Do not rely on OpenAPI operations in the core data link for message sending and receiving. Otherwise, risks may occur in the link.This operation is generally used to generate a resource list and does not query specific information.</p>
     * </blockquote>
     * 
     * @param request the request parameters of OnsTopicList  OnsTopicListRequest
     * @return OnsTopicListResponse
     */
    CompletableFuture<OnsTopicListResponse> onsTopicList(OnsTopicListRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: The OpenAPI operations provided by Alibaba Cloud are management API operations used to manage and query resources of Alibaba Cloud services. Integrate these operations only into management workflows. Do not rely on OpenAPI operations in the core data link for message sending and receiving. Otherwise, risks may occur in the link.This operation is generally used to determine the usage of topic resources. The response returned after you invoke this operation includes the total number of messages for the topic on the current server and the time when the last message was written.</p>
     * </blockquote>
     * 
     * @param request the request parameters of OnsTopicStatus  OnsTopicStatusRequest
     * @return OnsTopicStatusResponse
     */
    CompletableFuture<OnsTopicStatusResponse> onsTopicStatus(OnsTopicStatusRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: OpenAPI operations provided by Alibaba Cloud are management API operations used to manage and query resources of Alibaba Cloud services. Integrate these API operations only into management workflows. Do not rely on OpenAPI operations in the core data link for message sending and receiving. Otherwise, risks may occur in the workflows.</notice> This operation queries the subscription relationship between a group and a topic. If the consumer instance corresponding to the group ID is offline, no data is returned.</p>
     * </blockquote>
     * 
     * @param request the request parameters of OnsTopicSubDetail  OnsTopicSubDetailRequest
     * @return OnsTopicSubDetailResponse
     */
    CompletableFuture<OnsTopicSubDetailResponse> onsTopicSubDetail(OnsTopicSubDetailRequest request);

    /**
     * @deprecated OpenAPI OnsTopicUpdate is deprecated  * @description >Notice: The OpenAPI provided by Alibaba Cloud is a management API used to manage and query resources of Alibaba Cloud services. It is only recommended for integration in management scenarios. Do not rely on OpenAPI in the core data path of message sending and receiving. Otherwise, risks may be introduced to the link.This operation is generally used in scenarios where read or write operations are prohibited.
     * 
     * @param request the request parameters of OnsTopicUpdate  OnsTopicUpdateRequest
     * @return OnsTopicUpdateResponse
     */
    @Deprecated
    CompletableFuture<OnsTopicUpdateResponse> onsTopicUpdate(OnsTopicUpdateRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: 
     * Alibaba Cloud OpenAPI is a management API. Use it to manage and query resources for Alibaba Cloud services. Integrate this API for management purposes only. Do not use this API on the core data link for sending and receiving messages because this can create threats to your data link.</p>
     * </blockquote>
     * <ul>
     * <li>After you create a message trace query task by calling the <a href="https://help.aliyun.com/document_detail/445322.html">OnsTraceQueryByMsgId</a> or <a href="https://help.aliyun.com/document_detail/445324.html">OnsTraceQueryByMsgKey</a> operation, you receive a task ID. You can then call this operation to retrieve the details of the message trace. The task ID is the <strong>QueryId</strong> that is returned by the creation operation.</li>
     * <li>Message trace query tasks are time-consuming. If you call this operation immediately after creating a task, the query may return an empty result. If this occurs, wait for a short period and then retry the call.</li>
     * </ul>
     * 
     * @param request the request parameters of OnsTraceGetResult  OnsTraceGetResultRequest
     * @return OnsTraceGetResultResponse
     */
    CompletableFuture<OnsTraceGetResultResponse> onsTraceGetResult(OnsTraceGetResultRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: 
     * Alibaba Cloud OpenAPI are control-plane APIs for managing and querying Alibaba Cloud service resources. Integrate these APIs only on the control plane. Do not use OpenAPI in the core data link for sending and receiving messages because this can introduce threats to your data link.</p>
     * </blockquote>
     * 
     * @param request the request parameters of OnsTraceQueryByMsgId  OnsTraceQueryByMsgIdRequest
     * @return OnsTraceQueryByMsgIdResponse
     */
    CompletableFuture<OnsTraceQueryByMsgIdResponse> onsTraceQueryByMsgId(OnsTraceQueryByMsgIdRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: 
     * The OpenAPI provided by Alibaba Cloud is a control plane API used to manage and query resources for Alibaba Cloud services. Use this API for control plane integration only. Do not use OpenAPI in the core data link to send or receive messages. Otherwise, this may introduce threats to the data link.</p>
     * </blockquote>
     * 
     * @param request the request parameters of OnsTraceQueryByMsgKey  OnsTraceQueryByMsgKeyRequest
     * @return OnsTraceQueryByMsgKeyResponse
     */
    CompletableFuture<OnsTraceQueryByMsgKeyResponse> onsTraceQueryByMsgKey(OnsTraceQueryByMsgKeyRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: Alibaba Cloud OpenAPI is a control plane API used to manage and query resources of Alibaba Cloud services. You can integrate OpenAPI only on the control plane. Do not use OpenAPI for the core data link of message sending and receiving because this can pose a threat to the link.When you generate consumption data reports in a production environment, you can use this operation to query the following statistics for a specified group ID over a period of time:</p>
     * </blockquote>
     * <ul>
     * <li>A statistical curve of the total number of consumed messages</li>
     * <li>A statistical curve of the Transaction Per Second (TPS) for message consumption
     * If your application has a small and uneven volume of messages, querying by TPS may not return meaningful data. In this case, you can query the total number of consumed messages.</li>
     * </ul>
     * 
     * @param request the request parameters of OnsTrendGroupOutputTps  OnsTrendGroupOutputTpsRequest
     * @return OnsTrendGroupOutputTpsResponse
     */
    CompletableFuture<OnsTrendGroupOutputTpsResponse> onsTrendGroupOutputTps(OnsTrendGroupOutputTpsRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p> API operations provided by Alibaba Cloud are used to manage and query resources of Alibaba Cloud services. We recommend that you integrate these API operations only in management systems. Do not use these API operations in the core system of messaging services. Otherwise, system risks may occur.
     * You can call this operation to query the statistics of messages that are published to a specific topic in a production environment. You can query the number of messages that are published to the topic or the transactions per second (TPS) for message publishing within a specified time range based on your business requirements.
     * If your application publishes a small number of messages and does not publish messages at specific intervals, we recommend that you query the number of messages that are published to the topic during each sampling period because the statistics of TPS may not show a clear change trend.</p>
     * </blockquote>
     * 
     * @param request the request parameters of OnsTrendTopicInputTps  OnsTrendTopicInputTpsRequest
     * @return OnsTrendTopicInputTpsResponse
     */
    CompletableFuture<OnsTrendTopicInputTpsResponse> onsTrendTopicInputTps(OnsTrendTopicInputTpsRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: OpenAPI operations provided by Alibaba Cloud are management APIs used to manage and query Alibaba Cloud service resources. Integrate them only in management systems. Do not rely on OpenAPI operations in core data links for message sending and receiving. Otherwise, risks may occur.
     * This operation is used when you use ApsaraMQ for RocketMQ for the first time. You can use ApsaraMQ for RocketMQ only after you activate the service.
     * Currently, you can activate the ApsaraMQ for RocketMQ service only in the China (Hangzhou) region. No billing fees are incurred for activating the service.</p>
     * </blockquote>
     * 
     * @param request the request parameters of OpenOnsService  OpenOnsServiceRequest
     * @return OpenOnsServiceResponse
     */
    CompletableFuture<OpenOnsServiceResponse> openOnsService(OpenOnsServiceRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>API operations provided by Alibaba Cloud are used to manage and query resources of Alibaba Cloud services. We recommend that you integrate these API operations only in management systems. Do not use these API operations in the core system of messaging services. Otherwise, system risks may occur.
     * You can call this operation to attach tags to a source. You can use tags to classify resources in ApsaraMQ for RocketMQ. This can help you aggregate and search resources in an efficient manner.</p>
     * </blockquote>
     * 
     * @param request the request parameters of TagResources  TagResourcesRequest
     * @return TagResourcesResponse
     */
    CompletableFuture<TagResourcesResponse> tagResources(TagResourcesRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: 
     * Alibaba Cloud OpenAPI is a control-plane API. You can use it to manage and query Alibaba Cloud service resources. Integrate OpenAPI on the control plane only. Do not use OpenAPI for core data links that send and receive messages because this can introduce threats to your data links.</p>
     * </blockquote>
     * 
     * @param request the request parameters of UntagResources  UntagResourcesRequest
     * @return UntagResourcesResponse
     */
    CompletableFuture<UntagResourcesResponse> untagResources(UntagResourcesRequest request);

}
