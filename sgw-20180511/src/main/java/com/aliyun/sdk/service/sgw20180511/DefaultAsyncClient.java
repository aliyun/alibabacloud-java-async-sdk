// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sgw20180511;

import com.aliyun.core.http.*;
import com.aliyun.sdk.service.sgw20180511.models.*;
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
        this.product = "sgw";
        this.version = "2018-05-11";
        this.endpointRule = "regional";
        this.endpointMap = CommonUtil.buildMap(
            new TeaPair("cn-qingdao", "sgw.cn-shanghai.aliyuncs.com"),
            new TeaPair("cn-beijing", "sgw.cn-shanghai.aliyuncs.com"),
            new TeaPair("cn-chengdu", "sgw.cn-shanghai.aliyuncs.com"),
            new TeaPair("cn-zhangjiakou", "sgw.cn-shanghai.aliyuncs.com"),
            new TeaPair("cn-huhehaote", "sgw.cn-shanghai.aliyuncs.com"),
            new TeaPair("cn-hangzhou", "sgw.cn-shanghai.aliyuncs.com"),
            new TeaPair("cn-shenzhen", "sgw.cn-shanghai.aliyuncs.com"),
            new TeaPair("cn-hongkong", "sgw.cn-shanghai.aliyuncs.com"),
            new TeaPair("us-east-1", "sgw.us-west-1.aliyuncs.com"),
            new TeaPair("cn-guangzhou", "sgw.cn-shanghai.aliyuncs.com"),
            new TeaPair("cn-heyuan", "sgw.cn-shanghai.aliyuncs.com"),
            new TeaPair("cn-wulanchabu", "sgw.cn-shanghai.aliyuncs.com"),
            new TeaPair("cn-shenzhen-finance-1", "sgw.cn-shanghai-finance-1.aliyuncs.com")
        );
        this.REQUEST = TeaRequest.create().setProduct(product).setEndpointRule(endpointRule).setEndpointMap(endpointMap).setVersion(version);
    }

    @Override
    public void close() {
        this.handler.close();
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation, note the following items:</p>
     * <ul>
     * <li>Make sure that you have created an express synchronization group. If not, you can call CreateExpressSync to create an express synchronization group. The bucket of the synchronization group must be the same as the bucket of the share.</li>
     * <li>If the share name you specify is empty, the request is ignored.</li>
     * </ul>
     * 
     * @param request the request parameters of AddSharesToExpressSync  AddSharesToExpressSyncRequest
     * @return AddSharesToExpressSyncResponse
     */
    @Override
    public CompletableFuture<AddSharesToExpressSyncResponse> addSharesToExpressSync(AddSharesToExpressSyncRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("AddSharesToExpressSync").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(AddSharesToExpressSyncResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<AddSharesToExpressSyncResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <p>When you invoke this operation, take note of the following items:
     * &lt;props=&quot;china&quot;&gt;- Make sure that you fully understand the billing methods and <a href="https://www.alibabacloud.com/help/en/mns/product-overview/pricing-1">pricing</a> of Simple Message Queue (formerly MNS) before you invoke this operation. The fees for Simple Message Queue (formerly MNS) consist of topic and queue fees, and are billed on a daily basis. Each express synchronization group is billed as one topic, and each share added to the synchronization group is billed as one queue.&lt;props=&quot;intl&quot;&gt;- Make sure that you fully understand the billing methods and pricing of Simple Message Queue (formerly MNS) before you invoke this operation. The fees for Simple Message Queue (formerly MNS) consist of topic and queue fees, and are billed on a daily basis. Each express synchronization group is billed as one topic, and each share added to the synchronization group is billed as one queue.</p>
     * <ul>
     * <li>The express synchronization feature relies on Simple Message Queue (formerly MNS). Therefore, using express synchronization incurs fees for the corresponding service.</li>
     * <li>By using the express synchronization feature, you can add one or more shares connected to the same OSS bucket to a synchronization group. Any changes made to the data in the bucket are synchronized to the local clients of all shares in the synchronization group. This eliminates the need to perform reverse synchronization for each share individually, improving the efficiency and accuracy of data synchronization.</li>
     * <li>Currently, only standard, enhanced, and compute-optimized instance cloud storage gateways support the express synchronization feature.</li>
     * <li>Confirm that you have created a file gateway and added a cache. If not, create a file gateway and add a cache.</li>
     * <li>Confirm that you have created an OSS bucket and configured an NFS or SMB share between the file gateway and the OSS bucket.</li>
     * <li>You can invoke the DescribeSharesBucketInfoForExpressSync operation to query the information about buckets that can be added to an express synchronization group.</li>
     * <li>Confirm that you have activated Simple Message Queue (formerly MNS) and completed the authorization.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateExpressSync  CreateExpressSyncRequest
     * @return CreateExpressSyncResponse
     */
    @Override
    public CompletableFuture<CreateExpressSyncResponse> createExpressSync(CreateExpressSyncRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateExpressSync").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateExpressSyncResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateExpressSyncResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <p>When you invoke this operation, take note of the following items:
     * &lt;props=&quot;china&quot;&gt;- Make sure that you fully understand the billing methods and <a href="https://www.aliyun.com/price/product?spm=5176.144914.752642.btn2.1fea7d70I6QIr5&aly_as=C81M1m5N#/hcs_sgw/detail">pricing</a> of Cloud Storage Gateway before you invoke this operation.&lt;props=&quot;intl&quot;&gt;- Make sure that you fully understand the billing methods and pricing of Cloud Storage Gateway before you invoke this operation.</p>
     * <ul>
     * <li>You have registered an Alibaba Cloud account and completed real-name verification.</li>
     * <li>You have activated Cloud Storage Gateway.</li>
     * <li>You have an active VPC and vSwitch in the region where you want to create a cloud gateway.</li>
     * <li>You have an active Elastic Computing Service in the region where you want to create a cloud gateway, and the server belongs to the VPC that you created.</li>
     * <li>Before you create a gateway, make sure that you have created a gateway cluster. If you have not created a gateway cluster, you can invoke the <a href="https://help.aliyun.com/document_detail/170260.html">CreateStorageBundle</a> operation to create one.</li>
     * <li>If the billing method of your gateway is subscription, you must use the purchase URL returned in the response to purchase the gateway after you invoke this operation.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateGateway  CreateGatewayRequest
     * @return CreateGatewayResponse
     */
    @Override
    public CompletableFuture<CreateGatewayResponse> createGateway(CreateGatewayRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateGateway").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateGatewayResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateGatewayResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation, note the following items:</p>
     * <ul>
     * <li>A block gateway is created and deployed. If you use the cache mode, the gateway must have an unused cache disk. If you use the write-through mode, a cache disk is not required.</li>
     * <li>You have an Object Storage Service (OSS) bucket.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateGatewayBlockVolume  CreateGatewayBlockVolumeRequest
     * @return CreateGatewayBlockVolumeResponse
     */
    @Override
    public CompletableFuture<CreateGatewayBlockVolumeResponse> createGatewayBlockVolume(CreateGatewayBlockVolumeRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateGatewayBlockVolume").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateGatewayBlockVolumeResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateGatewayBlockVolumeResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <p>When you call this operation, note the following items:</p>
     * <ul>
     * <li>This operation is valid only for online gateways.</li>
     * <li>If the gateway uses the subscription billing method, this operation returns a buyURL. The cache disk is automatically created after you complete the payment.</li>
     * <li>If the gateway uses the pay-as-you-go billing method, this operation returns the ID of the task that creates the cache disk.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateGatewayCacheDisk  CreateGatewayCacheDiskRequest
     * @return CreateGatewayCacheDiskResponse
     */
    @Override
    public CompletableFuture<CreateGatewayCacheDiskResponse> createGatewayCacheDisk(CreateGatewayCacheDiskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateGatewayCacheDisk").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateGatewayCacheDiskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateGatewayCacheDiskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation, take note of the following items:</p>
     * <ul>
     * <li>A file gateway is deployed and has an unused cache disk.</li>
     * <li>You have an Object Storage Service (OSS) bucket.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateGatewayFileShare  CreateGatewayFileShareRequest
     * @return CreateGatewayFileShareResponse
     */
    @Override
    public CompletableFuture<CreateGatewayFileShareResponse> createGatewayFileShare(CreateGatewayFileShareRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateGatewayFileShare").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateGatewayFileShareResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateGatewayFileShareResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of CreateGatewayLogging  CreateGatewayLoggingRequest
     * @return CreateGatewayLoggingResponse
     */
    @Override
    public CompletableFuture<CreateGatewayLoggingResponse> createGatewayLogging(CreateGatewayLoggingRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateGatewayLogging").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateGatewayLoggingResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateGatewayLoggingResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation, note the following items:</p>
     * <ul>
     * <li>If your Cloud Storage Gateway is connected to an AD server, this operation fails. In this case, you can create an SMB user on the AD server.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateGatewaySMBUser  CreateGatewaySMBUserRequest
     * @return CreateGatewaySMBUserResponse
     */
    @Override
    public CompletableFuture<CreateGatewaySMBUserResponse> createGatewaySMBUser(CreateGatewaySMBUserRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateGatewaySMBUser").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateGatewaySMBUserResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateGatewaySMBUserResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of CreateStorageBundle  CreateStorageBundleRequest
     * @return CreateStorageBundleResponse
     */
    @Override
    public CompletableFuture<CreateStorageBundleResponse> createStorageBundle(CreateStorageBundleRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateStorageBundle").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateStorageBundleResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateStorageBundleResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DeleteExpressSync  DeleteExpressSyncRequest
     * @return DeleteExpressSyncResponse
     */
    @Override
    public CompletableFuture<DeleteExpressSyncResponse> deleteExpressSync(DeleteExpressSyncRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DeleteExpressSync").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteExpressSyncResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteExpressSyncResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <p>Take note of the following when you invoke this operation:</p>
     * <ul>
     * <li>You can delete only pay-as-you-go gateways.</li>
     * <li>You can delete only gateways that are in the initialization (Initialized), Activated, Running, Unknown, Failed, or Stopped state.</li>
     * <li>If you have deleted the instance in the Cloud Storage Gateway console but the instance is still displayed in the Resource Management console, this may be caused by cached information or synchronization delays. Wait a moment for the system to automatically update the status. If the status is not updated after a long time, try refreshing the page or wait for automatic synchronization.<blockquote>
     * <p>Warning: Deleting a gateway causes a break in your business and data synchronization. Proceed with caution.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of DeleteGateway  DeleteGatewayRequest
     * @return DeleteGatewayResponse
     */
    @Override
    public CompletableFuture<DeleteGatewayResponse> deleteGateway(DeleteGatewayRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DeleteGateway").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteGatewayResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteGatewayResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DeleteGatewayBlockVolumes  DeleteGatewayBlockVolumesRequest
     * @return DeleteGatewayBlockVolumesResponse
     */
    @Override
    public CompletableFuture<DeleteGatewayBlockVolumesResponse> deleteGatewayBlockVolumes(DeleteGatewayBlockVolumesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DeleteGatewayBlockVolumes").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteGatewayBlockVolumesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteGatewayBlockVolumesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation, take note of the following items:</p>
     * <ul>
     * <li>This operation is valid only for online gateways.</li>
     * <li>You can delete only pay-as-you-go cache disks.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteGatewayCacheDisk  DeleteGatewayCacheDiskRequest
     * @return DeleteGatewayCacheDiskResponse
     */
    @Override
    public CompletableFuture<DeleteGatewayCacheDiskResponse> deleteGatewayCacheDisk(DeleteGatewayCacheDiskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DeleteGatewayCacheDisk").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteGatewayCacheDiskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteGatewayCacheDiskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h3>Description</h3>
     * <blockquote>
     * <p>Warning: </p>
     * </blockquote>
     * <ul>
     * <li>Deleting a file share interrupts services and data synchronization. Use this operation with caution.</li>
     * <li>Before you delete a Network File System (NFS) share, unmount it from the client. If you delete the share or the gateway before you unmount it, the mount target cannot be unmounted. Subsequent operations on the mount directory will freeze or become unresponsive.</li>
     * <li>Deleting a file share does not stop billing for the gateway. If you no longer need the gateway, call the <a href="https://help.aliyun.com/zh/csg/developer-reference/api-sgw-2018-05-11-deletegateway?spm=a2c4g.11186623.help-menu-53923.d_5_1_3_1_3.15947491Vl7Ja9%5C&scm=20140722.H_2874297._.OR_help-T_cn~zh-V_1">DeleteGateway</a> operation to delete the gateway and avoid further charges.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteGatewayFileShares  DeleteGatewayFileSharesRequest
     * @return DeleteGatewayFileSharesResponse
     */
    @Override
    public CompletableFuture<DeleteGatewayFileSharesResponse> deleteGatewayFileShares(DeleteGatewayFileSharesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DeleteGatewayFileShares").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteGatewayFileSharesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteGatewayFileSharesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <p>Take note of the following items when you call this operation:</p>
     * <ul>
     * <li>If you no longer need the log monitoring feature, you can call this operation to delete the specified log monitoring.</li>
     * <li>Make sure that you have created a Cloud Storage Gateway and created gateway log monitoring.</li>
     * <li>You can delete gateway log monitoring only when its status is Enabled or Disabled.
     *  &lt;props=&quot;china&quot;&gt;- You can call the <a href="https://www.alibabacloud.com/help/en/csg/developer-reference/api-describegatewaylogging">DescribeGatewayLogging</a> operation to query the status of gateway log monitoring.&lt;props=&quot;intl&quot;&gt;- You can call the <a href="https://www.alibabacloud.com/help/zh/csg/developer-reference/api-describegatewaylogging?spm=a2c63.p38356.0.0.19107582L1BU5t">DescribeGatewayLogging</a> operation to query the status of gateway log monitoring.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteGatewayLogging  DeleteGatewayLoggingRequest
     * @return DeleteGatewayLoggingResponse
     */
    @Override
    public CompletableFuture<DeleteGatewayLoggingResponse> deleteGatewayLogging(DeleteGatewayLoggingRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DeleteGatewayLogging").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteGatewayLoggingResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteGatewayLoggingResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation, note the following items:</p>
     * <ul>
     * <li><p>Make sure that you have created a Cloud Storage Gateway. If you have not created one, you can call the CreateGateway operation to create a Cloud Storage Gateway.</p>
     * </li>
     * <li><p>If your Cloud Storage Gateway is connected to an AD server, this operation will fail. In this case, you can delete the SMB user on the AD server.</p>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of DeleteGatewaySMBUser  DeleteGatewaySMBUserRequest
     * @return DeleteGatewaySMBUserResponse
     */
    @Override
    public CompletableFuture<DeleteGatewaySMBUserResponse> deleteGatewaySMBUser(DeleteGatewaySMBUserRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DeleteGatewaySMBUser").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteGatewaySMBUserResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteGatewaySMBUserResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DeleteStorageBundle  DeleteStorageBundleRequest
     * @return DeleteStorageBundleResponse
     */
    @Override
    public CompletableFuture<DeleteStorageBundleResponse> deleteStorageBundle(DeleteStorageBundleRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DeleteStorageBundle").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteStorageBundleResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteStorageBundleResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation, note the following:</p>
     * <ul>
     * <li>This operation supports only pay-as-you-go cloud-based file gateways.</li>
     * <li>You can deploy only cloud-based file gateways that are in the Initialized status.</li>
     * <li>After the gateway is deployed, you can call the DescribeGateway operation to query the status of the gateway. The gateway is successfully deployed if its status is Running.</li>
     * </ul>
     * 
     * @param request the request parameters of DeployGateway  DeployGatewayRequest
     * @return DeployGatewayResponse
     */
    @Override
    public CompletableFuture<DeployGatewayResponse> deployGateway(DeployGatewayRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DeployGateway").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeployGatewayResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeployGatewayResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DescribeAccountConfig  DescribeAccountConfigRequest
     * @return DescribeAccountConfigResponse
     */
    @Override
    public CompletableFuture<DescribeAccountConfigResponse> describeAccountConfig(DescribeAccountConfigRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DescribeAccountConfig").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DescribeAccountConfigResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DescribeAccountConfigResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DescribeExpressSyncShares  DescribeExpressSyncSharesRequest
     * @return DescribeExpressSyncSharesResponse
     */
    @Override
    public CompletableFuture<DescribeExpressSyncSharesResponse> describeExpressSyncShares(DescribeExpressSyncSharesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DescribeExpressSyncShares").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DescribeExpressSyncSharesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DescribeExpressSyncSharesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DescribeExpressSyncs  DescribeExpressSyncsRequest
     * @return DescribeExpressSyncsResponse
     */
    @Override
    public CompletableFuture<DescribeExpressSyncsResponse> describeExpressSyncs(DescribeExpressSyncsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DescribeExpressSyncs").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DescribeExpressSyncsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DescribeExpressSyncsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <p>Take note of the following items when you call this operation:
     * &lt;props=&quot;china&quot;&gt;- Make sure that you fully understand the billing methods and <a href="https://www.aliyun.com/price/product?spm=5176.144914.752642.btn2.1fea7d70I6QIr5&aly_as=C81M1m5N#/hcs_sgw/detail">pricing</a> of Cloud Storage Gateway before calling this operation.
     * &lt;props=&quot;intl&quot;&gt;- Make sure that you fully understand the billing methods and pricing of Cloud Storage Gateway before calling this operation.</p>
     * <ul>
     * <li>If you need to purchase a gateway, you can use the purchase URL or renewal URL returned by this operation to purchase or renew the gateway.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeGateway  DescribeGatewayRequest
     * @return DescribeGatewayResponse
     */
    @Override
    public CompletableFuture<DescribeGatewayResponse> describeGateway(DescribeGatewayRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DescribeGateway").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DescribeGatewayResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DescribeGatewayResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DescribeGatewayADInfo  DescribeGatewayADInfoRequest
     * @return DescribeGatewayADInfoResponse
     */
    @Override
    public CompletableFuture<DescribeGatewayADInfoResponse> describeGatewayADInfo(DescribeGatewayADInfoRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DescribeGatewayADInfo").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DescribeGatewayADInfoResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DescribeGatewayADInfoResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>**</p>
     * 
     * @param request the request parameters of DescribeGatewayBlockVolumes  DescribeGatewayBlockVolumesRequest
     * @return DescribeGatewayBlockVolumesResponse
     */
    @Override
    public CompletableFuture<DescribeGatewayBlockVolumesResponse> describeGatewayBlockVolumes(DescribeGatewayBlockVolumesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DescribeGatewayBlockVolumes").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DescribeGatewayBlockVolumesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DescribeGatewayBlockVolumesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h3>Description</h3>
     * <p>Before you call this operation, note the following:
     * &lt;props=&quot;china&quot;&gt;</p>
     * <ul>
     * <li>Make sure that you understand the billing methods and <a href="https://www.aliyun.com/price/product?spm=5176.144914.752642.btn2.1fea7d70I6QIr5%5C&aly_as=C81M1m5N#/hcs_sgw/detail">prices</a> of Cloud Storage Gateway.
     * &lt;props=&quot;intl&quot;&gt;</li>
     * <li>Make sure that you understand the billing methods and prices of Cloud Storage Gateway.</li>
     * <li>You can use the renewal link that is returned by this operation to renew your gateway.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeGatewayCaches  DescribeGatewayCachesRequest
     * @return DescribeGatewayCachesResponse
     */
    @Override
    public CompletableFuture<DescribeGatewayCachesResponse> describeGatewayCaches(DescribeGatewayCachesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DescribeGatewayCaches").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DescribeGatewayCachesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DescribeGatewayCachesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DescribeGatewayCategories  DescribeGatewayCategoriesRequest
     * @return DescribeGatewayCategoriesResponse
     */
    @Override
    public CompletableFuture<DescribeGatewayCategoriesResponse> describeGatewayCategories(DescribeGatewayCategoriesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DescribeGatewayCategories").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DescribeGatewayCategoriesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DescribeGatewayCategoriesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DescribeGatewayClasses  DescribeGatewayClassesRequest
     * @return DescribeGatewayClassesResponse
     */
    @Override
    public CompletableFuture<DescribeGatewayClassesResponse> describeGatewayClasses(DescribeGatewayClassesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DescribeGatewayClasses").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DescribeGatewayClassesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DescribeGatewayClassesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DescribeGatewayDNS  DescribeGatewayDNSRequest
     * @return DescribeGatewayDNSResponse
     */
    @Override
    public CompletableFuture<DescribeGatewayDNSResponse> describeGatewayDNS(DescribeGatewayDNSRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DescribeGatewayDNS").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DescribeGatewayDNSResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DescribeGatewayDNSResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DescribeGatewayFileShares  DescribeGatewayFileSharesRequest
     * @return DescribeGatewayFileSharesResponse
     */
    @Override
    public CompletableFuture<DescribeGatewayFileSharesResponse> describeGatewayFileShares(DescribeGatewayFileSharesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DescribeGatewayFileShares").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DescribeGatewayFileSharesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DescribeGatewayFileSharesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DescribeGatewayFileStatus  DescribeGatewayFileStatusRequest
     * @return DescribeGatewayFileStatusResponse
     */
    @Override
    public CompletableFuture<DescribeGatewayFileStatusResponse> describeGatewayFileStatus(DescribeGatewayFileStatusRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DescribeGatewayFileStatus").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DescribeGatewayFileStatusResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DescribeGatewayFileStatusResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DescribeGatewayImages  DescribeGatewayImagesRequest
     * @return DescribeGatewayImagesResponse
     */
    @Override
    public CompletableFuture<DescribeGatewayImagesResponse> describeGatewayImages(DescribeGatewayImagesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DescribeGatewayImages").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DescribeGatewayImagesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DescribeGatewayImagesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DescribeGatewayLocations  DescribeGatewayLocationsRequest
     * @return DescribeGatewayLocationsResponse
     */
    @Override
    public CompletableFuture<DescribeGatewayLocationsResponse> describeGatewayLocations(DescribeGatewayLocationsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DescribeGatewayLocations").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DescribeGatewayLocationsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DescribeGatewayLocationsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DescribeGatewayLogging  DescribeGatewayLoggingRequest
     * @return DescribeGatewayLoggingResponse
     */
    @Override
    public CompletableFuture<DescribeGatewayLoggingResponse> describeGatewayLogging(DescribeGatewayLoggingRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DescribeGatewayLogging").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DescribeGatewayLoggingResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DescribeGatewayLoggingResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DescribeGatewayModificationClasses  DescribeGatewayModificationClassesRequest
     * @return DescribeGatewayModificationClassesResponse
     */
    @Override
    public CompletableFuture<DescribeGatewayModificationClassesResponse> describeGatewayModificationClasses(DescribeGatewayModificationClassesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DescribeGatewayModificationClasses").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DescribeGatewayModificationClassesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DescribeGatewayModificationClassesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DescribeGatewayNFSClients  DescribeGatewayNFSClientsRequest
     * @return DescribeGatewayNFSClientsResponse
     */
    @Override
    public CompletableFuture<DescribeGatewayNFSClientsResponse> describeGatewayNFSClients(DescribeGatewayNFSClientsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DescribeGatewayNFSClients").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DescribeGatewayNFSClientsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DescribeGatewayNFSClientsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DescribeGatewaySMBClients  DescribeGatewaySMBClientsRequest
     * @return DescribeGatewaySMBClientsResponse
     */
    @Override
    public CompletableFuture<DescribeGatewaySMBClientsResponse> describeGatewaySMBClients(DescribeGatewaySMBClientsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DescribeGatewaySMBClients").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DescribeGatewaySMBClientsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DescribeGatewaySMBClientsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DescribeGatewaySMBSecurityStrategy  DescribeGatewaySMBSecurityStrategyRequest
     * @return DescribeGatewaySMBSecurityStrategyResponse
     */
    @Override
    public CompletableFuture<DescribeGatewaySMBSecurityStrategyResponse> describeGatewaySMBSecurityStrategy(DescribeGatewaySMBSecurityStrategyRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DescribeGatewaySMBSecurityStrategy").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DescribeGatewaySMBSecurityStrategyResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DescribeGatewaySMBSecurityStrategyResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation, note the following:</p>
     * <ul>
     * <li>If you have added an Active Directory (AD) server to your Cloud Storage Gateway, this operation returns the list of SMB users on the server.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeGatewaySMBUsers  DescribeGatewaySMBUsersRequest
     * @return DescribeGatewaySMBUsersResponse
     */
    @Override
    public CompletableFuture<DescribeGatewaySMBUsersResponse> describeGatewaySMBUsers(DescribeGatewaySMBUsersRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DescribeGatewaySMBUsers").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DescribeGatewaySMBUsersResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DescribeGatewaySMBUsersResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DescribeGatewayTypes  DescribeGatewayTypesRequest
     * @return DescribeGatewayTypesResponse
     */
    @Override
    public CompletableFuture<DescribeGatewayTypesResponse> describeGatewayTypes(DescribeGatewayTypesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DescribeGatewayTypes").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DescribeGatewayTypesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DescribeGatewayTypesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DescribeGateways  DescribeGatewaysRequest
     * @return DescribeGatewaysResponse
     */
    @Override
    public CompletableFuture<DescribeGatewaysResponse> describeGateways(DescribeGatewaysRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DescribeGateways").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DescribeGatewaysResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DescribeGatewaysResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DescribeRegions  DescribeRegionsRequest
     * @return DescribeRegionsResponse
     */
    @Override
    public CompletableFuture<DescribeRegionsResponse> describeRegions(DescribeRegionsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DescribeRegions").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DescribeRegionsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DescribeRegionsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DescribeStorageBundle  DescribeStorageBundleRequest
     * @return DescribeStorageBundleResponse
     */
    @Override
    public CompletableFuture<DescribeStorageBundleResponse> describeStorageBundle(DescribeStorageBundleRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DescribeStorageBundle").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DescribeStorageBundleResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DescribeStorageBundleResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DescribeStorageBundles  DescribeStorageBundlesRequest
     * @return DescribeStorageBundlesResponse
     */
    @Override
    public CompletableFuture<DescribeStorageBundlesResponse> describeStorageBundles(DescribeStorageBundlesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DescribeStorageBundles").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DescribeStorageBundlesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DescribeStorageBundlesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DescribeTasks  DescribeTasksRequest
     * @return DescribeTasksResponse
     */
    @Override
    public CompletableFuture<DescribeTasksResponse> describeTasks(DescribeTasksRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DescribeTasks").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DescribeTasksResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DescribeTasksResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h3>Description</h3>
     * <p>Before you call this operation, note the following:</p>
     * <ul>
     * <li>You can call this operation to temporarily disable the log monitoring feature for a gateway.</li>
     * <li>Make sure that you have created a Cloud Storage Gateway and enabled the log monitoring feature for it. The status of the log monitoring feature must be Enabled.</li>
     * <li>You can call the DescribeGatewayLogging operation to query the status of the log monitoring feature for a gateway.</li>
     * </ul>
     * 
     * @param request the request parameters of DisableGatewayLogging  DisableGatewayLoggingRequest
     * @return DisableGatewayLoggingResponse
     */
    @Override
    public CompletableFuture<DisableGatewayLoggingResponse> disableGatewayLogging(DisableGatewayLoggingRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DisableGatewayLogging").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DisableGatewayLoggingResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DisableGatewayLoggingResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h3>Description</h3>
     * <p>Before you call this operation, note the following:</p>
     * <ul>
     * <li>You can call this operation to enable the log monitoring feature for a specified gateway.</li>
     * <li>Make sure that a Cloud Storage Gateway is created and that the log monitoring feature for the gateway is in the Disabled state.</li>
     * <li>You can call the DescribeGatewayLogging operation to query the status of gateway log monitoring.</li>
     * </ul>
     * 
     * @param request the request parameters of EnableGatewayLogging  EnableGatewayLoggingRequest
     * @return EnableGatewayLoggingResponse
     */
    @Override
    public CompletableFuture<EnableGatewayLoggingResponse> enableGatewayLogging(EnableGatewayLoggingRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("EnableGatewayLogging").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(EnableGatewayLoggingResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<EnableGatewayLoggingResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Before you call this operation, note the following:
     * &lt;props=&quot;china&quot;&gt;Before you call this operation, make sure that you are familiar with the billing and <a href="https://www.aliyun.com/price/product?spm=5176.144914.752642.btn2.1fea7d70I6QIr5%5C&aly_as=C81M1m5N#/hcs_sgw/detail">pricing</a> of Cloud Storage Gateway. &lt;props=&quot;intl&quot;&gt;Before you call this operation, make sure that you are familiar with the billing and pricing of Cloud Storage Gateway.</p>
     * <ul>
     * <li>Make sure that a cache disk is created. You can use the purchase URL returned by this operation to complete the payment and expand the cache disk.</li>
     * <li>The maximum cache disk capacity is 4 TB for a Basic gateway, 8 TB for a Medium gateway, and 32 TB for an Enhanced or Performance gateway.</li>
     * <li>Cloud Storage Gateway lets you scale out cache disks, but you cannot scale them in.</li>
     * </ul>
     * 
     * @param request the request parameters of ExpandCacheDisk  ExpandCacheDiskRequest
     * @return ExpandCacheDiskResponse
     */
    @Override
    public CompletableFuture<ExpandCacheDiskResponse> expandCacheDisk(ExpandCacheDiskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("ExpandCacheDisk").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ExpandCacheDiskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ExpandCacheDiskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Before you call this operation, take note of the following information:
     * In the virtual environment where the on-premises gateway is installed, you must first increase the capacity of the cache disk that corresponds to the share.</p>
     * 
     * @param request the request parameters of ExpandGatewayFileShare  ExpandGatewayFileShareRequest
     * @return ExpandGatewayFileShareResponse
     */
    @Override
    public CompletableFuture<ExpandGatewayFileShareResponse> expandGatewayFileShare(ExpandGatewayFileShareRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("ExpandGatewayFileShare").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ExpandGatewayFileShareResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ExpandGatewayFileShareResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation, note the following:
     * If the gateway and the target OSS bucket are in different regions, you must call this operation to expand the public bandwidth for cross-region mounting.</p>
     * 
     * @param request the request parameters of ExpandGatewayNetworkBandwidth  ExpandGatewayNetworkBandwidthRequest
     * @return ExpandGatewayNetworkBandwidthResponse
     */
    @Override
    public CompletableFuture<ExpandGatewayNetworkBandwidthResponse> expandGatewayNetworkBandwidth(ExpandGatewayNetworkBandwidthRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("ExpandGatewayNetworkBandwidth").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ExpandGatewayNetworkBandwidthResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ExpandGatewayNetworkBandwidthResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ListAlertEvents  ListAlertEventsRequest
     * @return ListAlertEventsResponse
     */
    @Override
    public CompletableFuture<ListAlertEventsResponse> listAlertEvents(ListAlertEventsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("ListAlertEvents").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListAlertEventsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListAlertEventsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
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
     * @param request the request parameters of ModifyGateway  ModifyGatewayRequest
     * @return ModifyGatewayResponse
     */
    @Override
    public CompletableFuture<ModifyGatewayResponse> modifyGateway(ModifyGatewayRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("ModifyGateway").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ModifyGatewayResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ModifyGatewayResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <p>When you call this operation, note the following:
     * &lt;props=&quot;china&quot;&gt;- Make sure that you fully understand the billing methods and <a href="https://www.aliyun.com/price/product?spm=5176.144914.752642.btn2.1fea7d70I6QIr5&aly_as=C81M1m5N#/hcs_sgw/detail">pricing</a> of Cloud Storage Gateway before you call this operation.
     * &lt;props=&quot;intl&quot;&gt;- Make sure that you fully understand the billing methods of Cloud Storage Gateway before you call this operation.</p>
     * <ul>
     * <li>If your gateway uses the subscription billing method, you must use the purchase link returned in the response to complete the purchase and upgrade the gateway specifications.</li>
     * <li>You can call the DescribeGatewayModificationClasses operation to query the specifications to which a specified online gateway can be upgraded.</li>
     * <li>You can only upgrade an online gateway to a supported higher specification. You cannot downgrade an online gateway.</li>
     * </ul>
     * 
     * @param request the request parameters of ModifyGatewayClass  ModifyGatewayClassRequest
     * @return ModifyGatewayClassResponse
     */
    @Override
    public CompletableFuture<ModifyGatewayClassResponse> modifyGatewayClass(ModifyGatewayClassRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("ModifyGatewayClass").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ModifyGatewayClassResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ModifyGatewayClassResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ModifyGatewayFileShareWatermark  ModifyGatewayFileShareWatermarkRequest
     * @return ModifyGatewayFileShareWatermarkResponse
     */
    @Override
    public CompletableFuture<ModifyGatewayFileShareWatermarkResponse> modifyGatewayFileShareWatermark(ModifyGatewayFileShareWatermarkRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("ModifyGatewayFileShareWatermark").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ModifyGatewayFileShareWatermarkResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ModifyGatewayFileShareWatermarkResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of ModifyStorageBundle  ModifyStorageBundleRequest
     * @return ModifyStorageBundleResponse
     */
    @Override
    public CompletableFuture<ModifyStorageBundleResponse> modifyStorageBundle(ModifyStorageBundleRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("ModifyStorageBundle").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ModifyStorageBundleResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ModifyStorageBundleResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of OpenSgwService  OpenSgwServiceRequest
     * @return OpenSgwServiceResponse
     */
    @Override
    public CompletableFuture<OpenSgwServiceResponse> openSgwService(OpenSgwServiceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("OpenSgwService").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OpenSgwServiceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OpenSgwServiceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of RemoveSharesFromExpressSync  RemoveSharesFromExpressSyncRequest
     * @return RemoveSharesFromExpressSyncResponse
     */
    @Override
    public CompletableFuture<RemoveSharesFromExpressSyncResponse> removeSharesFromExpressSync(RemoveSharesFromExpressSyncRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("RemoveSharesFromExpressSync").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(RemoveSharesFromExpressSyncResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<RemoveSharesFromExpressSyncResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <blockquote>
     * <p>Warning: Restarting a file share causes temporary service interruptions. Proceed with caution.</p>
     * </blockquote>
     * 
     * @param request the request parameters of RestartFileShares  RestartFileSharesRequest
     * @return RestartFileSharesResponse
     */
    @Override
    public CompletableFuture<RestartFileSharesResponse> restartFileShares(RestartFileSharesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("RestartFileShares").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(RestartFileSharesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<RestartFileSharesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation, note the following:</p>
     * <ul>
     * <li>If you want to add an AD server, ensure that the AD server information is valid and the gateway can access the AD server using its DNS. You can call the SetGatewayDNS operation to set the DNS for the Cloud Storage Gateway.</li>
     * <li>If you add AD server information and information for another AD server already exists, the new information overwrites the existing information.</li>
     * <li>To purge the AD server information, set the IsEnabled parameter to false.</li>
     * </ul>
     * 
     * @param request the request parameters of SetGatewayADInfo  SetGatewayADInfoRequest
     * @return SetGatewayADInfoResponse
     */
    @Override
    public CompletableFuture<SetGatewayADInfoResponse> setGatewayADInfo(SetGatewayADInfoRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SetGatewayADInfo").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SetGatewayADInfoResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SetGatewayADInfoResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Before you call this operation, note the following:</p>
     * <ul>
     * <li>If the Cloud Storage Gateway has existing DNS server information, it is overwritten by the information that you specify.</li>
     * <li>Ensure that the DNS server information that you specify is valid.</li>
     * </ul>
     * 
     * @param request the request parameters of SetGatewayDNS  SetGatewayDNSRequest
     * @return SetGatewayDNSResponse
     */
    @Override
    public CompletableFuture<SetGatewayDNSResponse> setGatewayDNS(SetGatewayDNSRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SetGatewayDNS").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SetGatewayDNSResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SetGatewayDNSResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of SetGatewaySMBSecurityStrategy  SetGatewaySMBSecurityStrategyRequest
     * @return SetGatewaySMBSecurityStrategyResponse
     */
    @Override
    public CompletableFuture<SetGatewaySMBSecurityStrategyResponse> setGatewaySMBSecurityStrategy(SetGatewaySMBSecurityStrategyRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SetGatewaySMBSecurityStrategy").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SetGatewaySMBSecurityStrategyResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SetGatewaySMBSecurityStrategyResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>If you have a large number of instances, you can create multiple tags and add these tags to the instances. Then, you can query instances by tag.</p>
     * <ul>
     * <li>A tag consists of a key and a value. Each key must be unique in a region within an Alibaba Cloud account. Different keys can be mapped to the same value.</li>
     * <li>If you specify a tag that does not exist, the tag is automatically created and added to the specified gateway.</li>
     * <li>If the key of the tag that you want to add to a gateway is the same as the key of an existing tag that is added to the gateway, the tag that you want to add overwrites the existing tag.</li>
     * <li>You can attach up to 20 tags to each gateway.</li>
     * <li>You can attach tags to up to 50 gateways in an API request.</li>
     * </ul>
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
     * @param request the request parameters of TriggerGatewayRemoteSync  TriggerGatewayRemoteSyncRequest
     * @return TriggerGatewayRemoteSyncResponse
     */
    @Override
    public CompletableFuture<TriggerGatewayRemoteSyncResponse> triggerGatewayRemoteSync(TriggerGatewayRemoteSyncRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("TriggerGatewayRemoteSync").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(TriggerGatewayRemoteSyncResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<TriggerGatewayRemoteSyncResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation, note the following:</p>
     * <ul>
     * <li>You can detach a maximum of 20 tags at a time.</li>
     * <li>After a tag is detached from an instance, the tag is automatically deleted if it is not attached to any other instances.</li>
     * </ul>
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

    /**
     * <b>description</b> :
     * <p>Before you call this operation, note the following:</p>
     * <ul>
     * <li>You have created and deployed an iSCSI gateway and configured a block volume.</li>
     * <li>This operation updates all exposed parameters of the block volume. If you do not want to update a specific parameter, you must specify its initial value in the request. Otherwise, the parameter is reset to its default value.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateGatewayBlockVolume  UpdateGatewayBlockVolumeRequest
     * @return UpdateGatewayBlockVolumeResponse
     */
    @Override
    public CompletableFuture<UpdateGatewayBlockVolumeResponse> updateGatewayBlockVolume(UpdateGatewayBlockVolumeRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("UpdateGatewayBlockVolume").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateGatewayBlockVolumeResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateGatewayBlockVolumeResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Before you call this operation, note the following:</p>
     * <ul>
     * <li>You have created and deployed a file gateway, and configured a file share.</li>
     * <li>This operation updates all exposed parameters of the specified file share. If you do not want to change the value of a specific parameter, set it to its current value. Otherwise, it is reset to its default value.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateGatewayFileShare  UpdateGatewayFileShareRequest
     * @return UpdateGatewayFileShareResponse
     */
    @Override
    public CompletableFuture<UpdateGatewayFileShareResponse> updateGatewayFileShare(UpdateGatewayFileShareRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("UpdateGatewayFileShare").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateGatewayFileShareResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateGatewayFileShareResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h3><a href="#"></a>Usage notes</h3>
     * <p>When you call this operation, take note of the following items:</p>
     * <ul>
     * <li>You can update a gateway that is only in the Running or Activated state.</li>
     * <li>During the update process, the gateway cannot respond to other requests.
     * **
     * <strong>Warning</strong> Updating gateways will cause temporary business interruptions. Exercise caution when performing this operation.</li>
     * </ul>
     * 
     * @param request the request parameters of UpgradeGateway  UpgradeGatewayRequest
     * @return UpgradeGatewayResponse
     */
    @Override
    public CompletableFuture<UpgradeGatewayResponse> upgradeGateway(UpgradeGatewayRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("UpgradeGateway").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpgradeGatewayResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpgradeGatewayResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation, note the following items:</p>
     * <ul>
     * <li>You can call this operation only when the gateway is in the Running or Activated state.</li>
     * </ul>
     * 
     * @param request the request parameters of UploadGatewayLog  UploadGatewayLogRequest
     * @return UploadGatewayLogResponse
     */
    @Override
    public CompletableFuture<UploadGatewayLogResponse> uploadGatewayLog(UploadGatewayLogRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("UploadGatewayLog").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UploadGatewayLogResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UploadGatewayLogResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

}
