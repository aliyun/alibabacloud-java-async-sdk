// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ons20190214;

import com.aliyun.core.http.*;
import com.aliyun.sdk.service.ons20190214.models.*;
import darabonba.core.utils.*;
import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;

import java.util.concurrent.CompletableFuture;


/**
 * <p>Main client.</p>
 */
public final class DefaultAsyncClient implements AsyncClient {

    protected final String product;
    protected final String version;
    protected final String endpointRule;
    protected final java.util.Map<String, String> endpointMap;
    protected final TeaRequest REQUEST;
    protected final TeaAsyncHandler handler;

    protected DefaultAsyncClient(ClientConfiguration configuration) {
        this.handler = new TeaAsyncHandler(configuration);
        this.product = "Ons";
        this.version = "2019-02-14";
        this.endpointRule = "regional";
        this.endpointMap = CommonUtil.buildMap(
            new TeaPair("ap-northeast-2-pop", "ons.ap-northeast-1.aliyuncs.com"),
            new TeaPair("cn-beijing-finance-1", "ons.aliyuncs.com"),
            new TeaPair("cn-beijing-finance-pop", "ons.aliyuncs.com"),
            new TeaPair("cn-beijing-gov-1", "ons.aliyuncs.com"),
            new TeaPair("cn-beijing-nu16-b01", "ons.aliyuncs.com"),
            new TeaPair("cn-edge-1", "ons.aliyuncs.com"),
            new TeaPair("cn-fujian", "ons.aliyuncs.com"),
            new TeaPair("cn-haidian-cm12-c01", "ons.aliyuncs.com"),
            new TeaPair("cn-hangzhou-bj-b01", "ons.aliyuncs.com"),
            new TeaPair("cn-hangzhou-internal-prod-1", "ons.aliyuncs.com"),
            new TeaPair("cn-hangzhou-internal-test-1", "ons.aliyuncs.com"),
            new TeaPair("cn-hangzhou-internal-test-2", "ons.aliyuncs.com"),
            new TeaPair("cn-hangzhou-internal-test-3", "ons.aliyuncs.com"),
            new TeaPair("cn-hangzhou-test-306", "ons.aliyuncs.com"),
            new TeaPair("cn-hongkong-finance-pop", "ons.aliyuncs.com"),
            new TeaPair("cn-qingdao-nebula", "ons.aliyuncs.com"),
            new TeaPair("cn-shanghai-et15-b01", "ons.aliyuncs.com"),
            new TeaPair("cn-shanghai-et2-b01", "ons.aliyuncs.com"),
            new TeaPair("cn-shanghai-inner", "ons.aliyuncs.com"),
            new TeaPair("cn-shanghai-internal-test-1", "ons.aliyuncs.com"),
            new TeaPair("cn-shenzhen-inner", "ons.aliyuncs.com"),
            new TeaPair("cn-shenzhen-st4-d01", "ons.aliyuncs.com"),
            new TeaPair("cn-shenzhen-su18-b01", "ons.aliyuncs.com"),
            new TeaPair("cn-wuhan", "ons.aliyuncs.com"),
            new TeaPair("cn-yushanfang", "ons.aliyuncs.com"),
            new TeaPair("cn-zhangbei-na61-b01", "ons.aliyuncs.com"),
            new TeaPair("cn-zhangjiakou-na62-a01", "ons.aliyuncs.com"),
            new TeaPair("cn-zhengzhou-nebula-1", "ons.aliyuncs.com"),
            new TeaPair("eu-west-1-oxs", "ons.ap-northeast-1.aliyuncs.com"),
            new TeaPair("rus-west-1-pop", "ons.ap-northeast-1.aliyuncs.com")
        );
        this.REQUEST = TeaRequest.create().setProduct(product).setEndpointRule(endpointRule).setEndpointMap(endpointMap).setVersion(version);
    }

    @Override
    public void close() {
        this.handler.close();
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
    @Override
    public CompletableFuture<ListTagResourcesResponse> listTagResources(ListTagResourcesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("ListTagResources").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListTagResourcesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListTagResourcesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: OpenAPI operations provided by Alibaba Cloud are management and control API operations used to manage and query resources of Alibaba Cloud services. Integrate these API operations only into management and control links. Do not rely on OpenAPI operations in the core data links for message sending and receiving. Otherwise, risks may occur in the links. You can query the message consumption backlog when you need to monitor the consumption progress of a group ID in a production environment. This helps you roughly estimate the message consumption and delay. You can query the message consumption backlog of all topics to which the group ID subscribes, as well as the message consumption backlog of each topic.</p>
     * </blockquote>
     * 
     * @param request the request parameters of OnsConsumerAccumulate  OnsConsumerAccumulateRequest
     * @return OnsConsumerAccumulateResponse
     */
    @Override
    public CompletableFuture<OnsConsumerAccumulateResponse> onsConsumerAccumulate(OnsConsumerAccumulateRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("OnsConsumerAccumulate").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OnsConsumerAccumulateResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OnsConsumerAccumulateResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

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
    @Override
    public CompletableFuture<OnsConsumerGetConnectionResponse> onsConsumerGetConnection(OnsConsumerGetConnectionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("OnsConsumerGetConnection").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OnsConsumerGetConnectionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OnsConsumerGetConnectionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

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
    @Override
    public CompletableFuture<OnsConsumerResetOffsetResponse> onsConsumerResetOffset(OnsConsumerResetOffsetRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("OnsConsumerResetOffset").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OnsConsumerResetOffsetResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OnsConsumerResetOffsetResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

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
    @Override
    public CompletableFuture<OnsConsumerStatusResponse> onsConsumerStatus(OnsConsumerStatusRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("OnsConsumerStatus").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OnsConsumerStatusResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OnsConsumerStatusResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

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
    @Override
    public CompletableFuture<OnsConsumerTimeSpanResponse> onsConsumerTimeSpan(OnsConsumerTimeSpanRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("OnsConsumerTimeSpan").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OnsConsumerTimeSpanResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OnsConsumerTimeSpanResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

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
    @Override
    public CompletableFuture<OnsDLQMessageGetByIdResponse> onsDLQMessageGetById(OnsDLQMessageGetByIdRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("OnsDLQMessageGetById").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OnsDLQMessageGetByIdResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OnsDLQMessageGetByIdResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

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
    @Override
    public CompletableFuture<OnsDLQMessagePageQueryByGroupIdResponse> onsDLQMessagePageQueryByGroupId(OnsDLQMessagePageQueryByGroupIdRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("OnsDLQMessagePageQueryByGroupId").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OnsDLQMessagePageQueryByGroupIdResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OnsDLQMessagePageQueryByGroupIdResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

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
    @Override
    public CompletableFuture<OnsDLQMessageResendByIdResponse> onsDLQMessageResendById(OnsDLQMessageResendByIdRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("OnsDLQMessageResendById").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OnsDLQMessageResendByIdResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OnsDLQMessageResendByIdResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p><notice>The OpenAPI operations provided by Alibaba Cloud are management APIs used to manage and query resources of Alibaba Cloud services. Integrate these APIs only into management and control links. Do not rely on OpenAPI operations in the core data link for sending and receiving messages. Otherwise, risks may occur in the link.</notice></p>
     * 
     * @param request the request parameters of OnsGroupConsumerUpdate  OnsGroupConsumerUpdateRequest
     * @return OnsGroupConsumerUpdateResponse
     */
    @Override
    public CompletableFuture<OnsGroupConsumerUpdateResponse> onsGroupConsumerUpdate(OnsGroupConsumerUpdateRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("OnsGroupConsumerUpdate").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OnsGroupConsumerUpdateResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OnsGroupConsumerUpdateResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: Alibaba Cloud OpenAPI is a management API. You can use it to manage and query Alibaba Cloud service resources. Integrate this API for management purposes only. Do not use this API for core data links to send and receive messages because this can introduce security threats.This operation is typically used to create a new group for deploying new applications or implementing business logic.</p>
     * </blockquote>
     * 
     * @param request the request parameters of OnsGroupCreate  OnsGroupCreateRequest
     * @return OnsGroupCreateResponse
     */
    @Override
    public CompletableFuture<OnsGroupCreateResponse> onsGroupCreate(OnsGroupCreateRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("OnsGroupCreate").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OnsGroupCreateResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OnsGroupCreateResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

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
    @Override
    public CompletableFuture<OnsGroupDeleteResponse> onsGroupDelete(OnsGroupDeleteRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("OnsGroupDelete").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OnsGroupDeleteResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OnsGroupDeleteResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: OpenAPI operations provided by Alibaba Cloud are management API operations used to manage and query resources of Alibaba Cloud services. We recommend that you integrate these operations only into management workflows. Do not rely on OpenAPI operations in core data links for message sending and receiving. Otherwise, risks may occur in the workflows.</p>
     * </blockquote>
     * 
     * @param request the request parameters of OnsGroupList  OnsGroupListRequest
     * @return OnsGroupListResponse
     */
    @Override
    public CompletableFuture<OnsGroupListResponse> onsGroupList(OnsGroupListRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("OnsGroupList").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OnsGroupListResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OnsGroupListResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: OpenAPI operations provided by Alibaba Cloud are management and control APIs used to manage and query resources of Alibaba Cloud services. Integrate these APIs only into management and control workflows. Do not rely on OpenAPI operations in the core data link for message sending and receiving. Otherwise, risks may be introduced to the workflows.</p>
     * </blockquote>
     * 
     * @param request the request parameters of OnsGroupSubDetail  OnsGroupSubDetailRequest
     * @return OnsGroupSubDetailResponse
     */
    @Override
    public CompletableFuture<OnsGroupSubDetailResponse> onsGroupSubDetail(OnsGroupSubDetailRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("OnsGroupSubDetail").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OnsGroupSubDetailResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OnsGroupSubDetailResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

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
    @Override
    public CompletableFuture<OnsInstanceBaseInfoResponse> onsInstanceBaseInfo(OnsInstanceBaseInfoRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("OnsInstanceBaseInfo").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OnsInstanceBaseInfoResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OnsInstanceBaseInfoResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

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
    @Override
    public CompletableFuture<OnsInstanceCreateResponse> onsInstanceCreate(OnsInstanceCreateRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("OnsInstanceCreate").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OnsInstanceCreateResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OnsInstanceCreateResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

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
    @Override
    public CompletableFuture<OnsInstanceDeleteResponse> onsInstanceDelete(OnsInstanceDeleteRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("OnsInstanceDelete").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OnsInstanceDeleteResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OnsInstanceDeleteResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: OpenAPI operations provided by Alibaba Cloud are management APIs used to manage and query resources of Alibaba Cloud services. Integrate these APIs only into management workflows. Do not rely on OpenAPI operations in the core data link for message sending and receiving. Otherwise, risks may occur in the link.</p>
     * </blockquote>
     * 
     * @param request the request parameters of OnsInstanceInServiceList  OnsInstanceInServiceListRequest
     * @return OnsInstanceInServiceListResponse
     */
    @Override
    public CompletableFuture<OnsInstanceInServiceListResponse> onsInstanceInServiceList(OnsInstanceInServiceListRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("OnsInstanceInServiceList").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OnsInstanceInServiceListResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OnsInstanceInServiceListResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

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
    @Override
    public CompletableFuture<OnsInstanceUpdateResponse> onsInstanceUpdate(OnsInstanceUpdateRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("OnsInstanceUpdate").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OnsInstanceUpdateResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OnsInstanceUpdateResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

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
    @Override
    public CompletableFuture<OnsMessageDetailResponse> onsMessageDetail(OnsMessageDetailRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("OnsMessageDetail").setMethod(HttpMethod.GET).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OnsMessageDetailResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OnsMessageDetailResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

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
    @Override
    public CompletableFuture<OnsMessageGetByKeyResponse> onsMessageGetByKey(OnsMessageGetByKeyRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("OnsMessageGetByKey").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OnsMessageGetByKeyResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OnsMessageGetByKeyResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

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
    @Override
    public CompletableFuture<OnsMessageGetByMsgIdResponse> onsMessageGetByMsgId(OnsMessageGetByMsgIdRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("OnsMessageGetByMsgId").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OnsMessageGetByMsgIdResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OnsMessageGetByMsgIdResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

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
    @Override
    public CompletableFuture<OnsMessagePageQueryByTopicResponse> onsMessagePageQueryByTopic(OnsMessagePageQueryByTopicRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("OnsMessagePageQueryByTopic").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OnsMessagePageQueryByTopicResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OnsMessagePageQueryByTopicResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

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
    @Override
    public CompletableFuture<OnsMessagePushResponse> onsMessagePush(OnsMessagePushRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("OnsMessagePush").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OnsMessagePushResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OnsMessagePushResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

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
    @Override
    public CompletableFuture<OnsMessageTraceResponse> onsMessageTrace(OnsMessageTraceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("OnsMessageTrace").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OnsMessageTraceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OnsMessageTraceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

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
    @Override
    public CompletableFuture<OnsRegionListResponse> onsRegionList(OnsRegionListRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("OnsRegionList").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OnsRegionListResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OnsRegionListResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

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
    @Override
    public CompletableFuture<OnsTopicCreateResponse> onsTopicCreate(OnsTopicCreateRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("OnsTopicCreate").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OnsTopicCreateResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OnsTopicCreateResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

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
    @Override
    public CompletableFuture<OnsTopicDeleteResponse> onsTopicDelete(OnsTopicDeleteRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("OnsTopicDelete").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OnsTopicDeleteResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OnsTopicDeleteResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: OpenAPI operations provided by Alibaba Cloud are management API operations used to manage and query resources of Alibaba Cloud services. We recommend that you integrate these operations only into management workflows. Do not rely on OpenAPI operations in the core data link for message sending and receiving. Otherwise, risks may occur in the link.This operation is generally used to generate a resource list and does not query specific information.</p>
     * </blockquote>
     * 
     * @param request the request parameters of OnsTopicList  OnsTopicListRequest
     * @return OnsTopicListResponse
     */
    @Override
    public CompletableFuture<OnsTopicListResponse> onsTopicList(OnsTopicListRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("OnsTopicList").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OnsTopicListResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OnsTopicListResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: The OpenAPI operations provided by Alibaba Cloud are management API operations used to manage and query resources of Alibaba Cloud services. Integrate these operations only into management workflows. Do not rely on OpenAPI operations in the core data link for message sending and receiving. Otherwise, risks may occur in the link.This operation is generally used to determine the usage of topic resources. The response returned after you invoke this operation includes the total number of messages for the topic on the current server and the time when the last message was written.</p>
     * </blockquote>
     * 
     * @param request the request parameters of OnsTopicStatus  OnsTopicStatusRequest
     * @return OnsTopicStatusResponse
     */
    @Override
    public CompletableFuture<OnsTopicStatusResponse> onsTopicStatus(OnsTopicStatusRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("OnsTopicStatus").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OnsTopicStatusResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OnsTopicStatusResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: OpenAPI operations provided by Alibaba Cloud are management API operations used to manage and query resources of Alibaba Cloud services. Integrate these API operations only into management workflows. Do not rely on OpenAPI operations in the core data link for message sending and receiving. Otherwise, risks may occur in the workflows.</notice> This operation queries the subscription relationship between a group and a topic. If the consumer instance corresponding to the group ID is offline, no data is returned.</p>
     * </blockquote>
     * 
     * @param request the request parameters of OnsTopicSubDetail  OnsTopicSubDetailRequest
     * @return OnsTopicSubDetailResponse
     */
    @Override
    public CompletableFuture<OnsTopicSubDetailResponse> onsTopicSubDetail(OnsTopicSubDetailRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("OnsTopicSubDetail").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OnsTopicSubDetailResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OnsTopicSubDetailResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @deprecated OpenAPI OnsTopicUpdate is deprecated  * @description >Notice: The OpenAPI provided by Alibaba Cloud is a management API used to manage and query resources of Alibaba Cloud services. It is only recommended for integration in management scenarios. Do not rely on OpenAPI in the core data path of message sending and receiving. Otherwise, risks may be introduced to the link.This operation is generally used in scenarios where read or write operations are prohibited.
     * 
     * @param request the request parameters of OnsTopicUpdate  OnsTopicUpdateRequest
     * @return OnsTopicUpdateResponse
     */
    @Deprecated
    @Override
    public CompletableFuture<OnsTopicUpdateResponse> onsTopicUpdate(OnsTopicUpdateRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("OnsTopicUpdate").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OnsTopicUpdateResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OnsTopicUpdateResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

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
    @Override
    public CompletableFuture<OnsTraceGetResultResponse> onsTraceGetResult(OnsTraceGetResultRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("OnsTraceGetResult").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OnsTraceGetResultResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OnsTraceGetResultResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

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
    @Override
    public CompletableFuture<OnsTraceQueryByMsgIdResponse> onsTraceQueryByMsgId(OnsTraceQueryByMsgIdRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("OnsTraceQueryByMsgId").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OnsTraceQueryByMsgIdResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OnsTraceQueryByMsgIdResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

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
    @Override
    public CompletableFuture<OnsTraceQueryByMsgKeyResponse> onsTraceQueryByMsgKey(OnsTraceQueryByMsgKeyRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("OnsTraceQueryByMsgKey").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OnsTraceQueryByMsgKeyResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OnsTraceQueryByMsgKeyResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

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
    @Override
    public CompletableFuture<OnsTrendGroupOutputTpsResponse> onsTrendGroupOutputTps(OnsTrendGroupOutputTpsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("OnsTrendGroupOutputTps").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OnsTrendGroupOutputTpsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OnsTrendGroupOutputTpsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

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
    @Override
    public CompletableFuture<OnsTrendTopicInputTpsResponse> onsTrendTopicInputTps(OnsTrendTopicInputTpsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("OnsTrendTopicInputTps").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OnsTrendTopicInputTpsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OnsTrendTopicInputTpsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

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
    @Override
    public CompletableFuture<OpenOnsServiceResponse> openOnsService(OpenOnsServiceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("OpenOnsService").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OpenOnsServiceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OpenOnsServiceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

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
    @Override
    public CompletableFuture<TagResourcesResponse> tagResources(TagResourcesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("TagResources").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(TagResourcesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<TagResourcesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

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
    @Override
    public CompletableFuture<UntagResourcesResponse> untagResources(UntagResourcesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("UntagResources").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UntagResourcesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UntagResourcesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

}
