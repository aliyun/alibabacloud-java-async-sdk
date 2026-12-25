// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sgw20180511;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.sgw20180511.models.*;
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
     * <p>When you call this operation, note the following items:</p>
     * <ul>
     * <li>Make sure that you have created an express synchronization group. If not, you can call CreateExpressSync to create an express synchronization group. The bucket of the synchronization group must be the same as the bucket of the share.</li>
     * <li>If the share name you specify is empty, the request is ignored.</li>
     * </ul>
     * 
     * @param request the request parameters of AddSharesToExpressSync  AddSharesToExpressSyncRequest
     * @return AddSharesToExpressSyncResponse
     */
    CompletableFuture<AddSharesToExpressSyncResponse> addSharesToExpressSync(AddSharesToExpressSyncRequest request);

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
    CompletableFuture<CreateExpressSyncResponse> createExpressSync(CreateExpressSyncRequest request);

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
    CompletableFuture<CreateGatewayResponse> createGateway(CreateGatewayRequest request);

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
    CompletableFuture<CreateGatewayBlockVolumeResponse> createGatewayBlockVolume(CreateGatewayBlockVolumeRequest request);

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
    CompletableFuture<CreateGatewayCacheDiskResponse> createGatewayCacheDisk(CreateGatewayCacheDiskRequest request);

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
    CompletableFuture<CreateGatewayFileShareResponse> createGatewayFileShare(CreateGatewayFileShareRequest request);

    /**
     * @param request the request parameters of CreateGatewayLogging  CreateGatewayLoggingRequest
     * @return CreateGatewayLoggingResponse
     */
    CompletableFuture<CreateGatewayLoggingResponse> createGatewayLogging(CreateGatewayLoggingRequest request);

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
    CompletableFuture<CreateGatewaySMBUserResponse> createGatewaySMBUser(CreateGatewaySMBUserRequest request);

    /**
     * @param request the request parameters of CreateStorageBundle  CreateStorageBundleRequest
     * @return CreateStorageBundleResponse
     */
    CompletableFuture<CreateStorageBundleResponse> createStorageBundle(CreateStorageBundleRequest request);

    /**
     * @param request the request parameters of DeleteExpressSync  DeleteExpressSyncRequest
     * @return DeleteExpressSyncResponse
     */
    CompletableFuture<DeleteExpressSyncResponse> deleteExpressSync(DeleteExpressSyncRequest request);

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
    CompletableFuture<DeleteGatewayResponse> deleteGateway(DeleteGatewayRequest request);

    /**
     * @param request the request parameters of DeleteGatewayBlockVolumes  DeleteGatewayBlockVolumesRequest
     * @return DeleteGatewayBlockVolumesResponse
     */
    CompletableFuture<DeleteGatewayBlockVolumesResponse> deleteGatewayBlockVolumes(DeleteGatewayBlockVolumesRequest request);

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
    CompletableFuture<DeleteGatewayCacheDiskResponse> deleteGatewayCacheDisk(DeleteGatewayCacheDiskRequest request);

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
    CompletableFuture<DeleteGatewayFileSharesResponse> deleteGatewayFileShares(DeleteGatewayFileSharesRequest request);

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
    CompletableFuture<DeleteGatewayLoggingResponse> deleteGatewayLogging(DeleteGatewayLoggingRequest request);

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
    CompletableFuture<DeleteGatewaySMBUserResponse> deleteGatewaySMBUser(DeleteGatewaySMBUserRequest request);

    /**
     * @param request the request parameters of DeleteStorageBundle  DeleteStorageBundleRequest
     * @return DeleteStorageBundleResponse
     */
    CompletableFuture<DeleteStorageBundleResponse> deleteStorageBundle(DeleteStorageBundleRequest request);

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
    CompletableFuture<DeployGatewayResponse> deployGateway(DeployGatewayRequest request);

    /**
     * @param request the request parameters of DescribeAccountConfig  DescribeAccountConfigRequest
     * @return DescribeAccountConfigResponse
     */
    CompletableFuture<DescribeAccountConfigResponse> describeAccountConfig(DescribeAccountConfigRequest request);

    /**
     * @param request the request parameters of DescribeExpressSyncShares  DescribeExpressSyncSharesRequest
     * @return DescribeExpressSyncSharesResponse
     */
    CompletableFuture<DescribeExpressSyncSharesResponse> describeExpressSyncShares(DescribeExpressSyncSharesRequest request);

    /**
     * @param request the request parameters of DescribeExpressSyncs  DescribeExpressSyncsRequest
     * @return DescribeExpressSyncsResponse
     */
    CompletableFuture<DescribeExpressSyncsResponse> describeExpressSyncs(DescribeExpressSyncsRequest request);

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
    CompletableFuture<DescribeGatewayResponse> describeGateway(DescribeGatewayRequest request);

    /**
     * @param request the request parameters of DescribeGatewayADInfo  DescribeGatewayADInfoRequest
     * @return DescribeGatewayADInfoResponse
     */
    CompletableFuture<DescribeGatewayADInfoResponse> describeGatewayADInfo(DescribeGatewayADInfoRequest request);

    /**
     * <b>description</b> :
     * <p>**</p>
     * 
     * @param request the request parameters of DescribeGatewayBlockVolumes  DescribeGatewayBlockVolumesRequest
     * @return DescribeGatewayBlockVolumesResponse
     */
    CompletableFuture<DescribeGatewayBlockVolumesResponse> describeGatewayBlockVolumes(DescribeGatewayBlockVolumesRequest request);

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
    CompletableFuture<DescribeGatewayCachesResponse> describeGatewayCaches(DescribeGatewayCachesRequest request);

    /**
     * @param request the request parameters of DescribeGatewayCategories  DescribeGatewayCategoriesRequest
     * @return DescribeGatewayCategoriesResponse
     */
    CompletableFuture<DescribeGatewayCategoriesResponse> describeGatewayCategories(DescribeGatewayCategoriesRequest request);

    /**
     * @param request the request parameters of DescribeGatewayClasses  DescribeGatewayClassesRequest
     * @return DescribeGatewayClassesResponse
     */
    CompletableFuture<DescribeGatewayClassesResponse> describeGatewayClasses(DescribeGatewayClassesRequest request);

    /**
     * @param request the request parameters of DescribeGatewayDNS  DescribeGatewayDNSRequest
     * @return DescribeGatewayDNSResponse
     */
    CompletableFuture<DescribeGatewayDNSResponse> describeGatewayDNS(DescribeGatewayDNSRequest request);

    /**
     * @param request the request parameters of DescribeGatewayFileShares  DescribeGatewayFileSharesRequest
     * @return DescribeGatewayFileSharesResponse
     */
    CompletableFuture<DescribeGatewayFileSharesResponse> describeGatewayFileShares(DescribeGatewayFileSharesRequest request);

    /**
     * @param request the request parameters of DescribeGatewayFileStatus  DescribeGatewayFileStatusRequest
     * @return DescribeGatewayFileStatusResponse
     */
    CompletableFuture<DescribeGatewayFileStatusResponse> describeGatewayFileStatus(DescribeGatewayFileStatusRequest request);

    /**
     * @param request the request parameters of DescribeGatewayImages  DescribeGatewayImagesRequest
     * @return DescribeGatewayImagesResponse
     */
    CompletableFuture<DescribeGatewayImagesResponse> describeGatewayImages(DescribeGatewayImagesRequest request);

    /**
     * @param request the request parameters of DescribeGatewayLocations  DescribeGatewayLocationsRequest
     * @return DescribeGatewayLocationsResponse
     */
    CompletableFuture<DescribeGatewayLocationsResponse> describeGatewayLocations(DescribeGatewayLocationsRequest request);

    /**
     * @param request the request parameters of DescribeGatewayLogging  DescribeGatewayLoggingRequest
     * @return DescribeGatewayLoggingResponse
     */
    CompletableFuture<DescribeGatewayLoggingResponse> describeGatewayLogging(DescribeGatewayLoggingRequest request);

    /**
     * @param request the request parameters of DescribeGatewayModificationClasses  DescribeGatewayModificationClassesRequest
     * @return DescribeGatewayModificationClassesResponse
     */
    CompletableFuture<DescribeGatewayModificationClassesResponse> describeGatewayModificationClasses(DescribeGatewayModificationClassesRequest request);

    /**
     * @param request the request parameters of DescribeGatewayNFSClients  DescribeGatewayNFSClientsRequest
     * @return DescribeGatewayNFSClientsResponse
     */
    CompletableFuture<DescribeGatewayNFSClientsResponse> describeGatewayNFSClients(DescribeGatewayNFSClientsRequest request);

    /**
     * @param request the request parameters of DescribeGatewaySMBClients  DescribeGatewaySMBClientsRequest
     * @return DescribeGatewaySMBClientsResponse
     */
    CompletableFuture<DescribeGatewaySMBClientsResponse> describeGatewaySMBClients(DescribeGatewaySMBClientsRequest request);

    /**
     * @param request the request parameters of DescribeGatewaySMBSecurityStrategy  DescribeGatewaySMBSecurityStrategyRequest
     * @return DescribeGatewaySMBSecurityStrategyResponse
     */
    CompletableFuture<DescribeGatewaySMBSecurityStrategyResponse> describeGatewaySMBSecurityStrategy(DescribeGatewaySMBSecurityStrategyRequest request);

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
    CompletableFuture<DescribeGatewaySMBUsersResponse> describeGatewaySMBUsers(DescribeGatewaySMBUsersRequest request);

    /**
     * @param request the request parameters of DescribeGatewayTypes  DescribeGatewayTypesRequest
     * @return DescribeGatewayTypesResponse
     */
    CompletableFuture<DescribeGatewayTypesResponse> describeGatewayTypes(DescribeGatewayTypesRequest request);

    /**
     * @param request the request parameters of DescribeGateways  DescribeGatewaysRequest
     * @return DescribeGatewaysResponse
     */
    CompletableFuture<DescribeGatewaysResponse> describeGateways(DescribeGatewaysRequest request);

    /**
     * @param request the request parameters of DescribeRegions  DescribeRegionsRequest
     * @return DescribeRegionsResponse
     */
    CompletableFuture<DescribeRegionsResponse> describeRegions(DescribeRegionsRequest request);

    /**
     * @param request the request parameters of DescribeStorageBundle  DescribeStorageBundleRequest
     * @return DescribeStorageBundleResponse
     */
    CompletableFuture<DescribeStorageBundleResponse> describeStorageBundle(DescribeStorageBundleRequest request);

    /**
     * @param request the request parameters of DescribeStorageBundles  DescribeStorageBundlesRequest
     * @return DescribeStorageBundlesResponse
     */
    CompletableFuture<DescribeStorageBundlesResponse> describeStorageBundles(DescribeStorageBundlesRequest request);

    /**
     * @param request the request parameters of DescribeTasks  DescribeTasksRequest
     * @return DescribeTasksResponse
     */
    CompletableFuture<DescribeTasksResponse> describeTasks(DescribeTasksRequest request);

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
    CompletableFuture<DisableGatewayLoggingResponse> disableGatewayLogging(DisableGatewayLoggingRequest request);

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
    CompletableFuture<EnableGatewayLoggingResponse> enableGatewayLogging(EnableGatewayLoggingRequest request);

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
    CompletableFuture<ExpandCacheDiskResponse> expandCacheDisk(ExpandCacheDiskRequest request);

    /**
     * <b>description</b> :
     * <p>Before you call this operation, take note of the following information:
     * In the virtual environment where the on-premises gateway is installed, you must first increase the capacity of the cache disk that corresponds to the share.</p>
     * 
     * @param request the request parameters of ExpandGatewayFileShare  ExpandGatewayFileShareRequest
     * @return ExpandGatewayFileShareResponse
     */
    CompletableFuture<ExpandGatewayFileShareResponse> expandGatewayFileShare(ExpandGatewayFileShareRequest request);

    /**
     * <b>description</b> :
     * <p>When you call this operation, note the following:
     * If the gateway and the target OSS bucket are in different regions, you must call this operation to expand the public bandwidth for cross-region mounting.</p>
     * 
     * @param request the request parameters of ExpandGatewayNetworkBandwidth  ExpandGatewayNetworkBandwidthRequest
     * @return ExpandGatewayNetworkBandwidthResponse
     */
    CompletableFuture<ExpandGatewayNetworkBandwidthResponse> expandGatewayNetworkBandwidth(ExpandGatewayNetworkBandwidthRequest request);

    /**
     * @param request the request parameters of ListAlertEvents  ListAlertEventsRequest
     * @return ListAlertEventsResponse
     */
    CompletableFuture<ListAlertEventsResponse> listAlertEvents(ListAlertEventsRequest request);

    /**
     * @param request the request parameters of ListTagResources  ListTagResourcesRequest
     * @return ListTagResourcesResponse
     */
    CompletableFuture<ListTagResourcesResponse> listTagResources(ListTagResourcesRequest request);

    /**
     * @param request the request parameters of ModifyGateway  ModifyGatewayRequest
     * @return ModifyGatewayResponse
     */
    CompletableFuture<ModifyGatewayResponse> modifyGateway(ModifyGatewayRequest request);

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
    CompletableFuture<ModifyGatewayClassResponse> modifyGatewayClass(ModifyGatewayClassRequest request);

    /**
     * @param request the request parameters of ModifyGatewayFileShareWatermark  ModifyGatewayFileShareWatermarkRequest
     * @return ModifyGatewayFileShareWatermarkResponse
     */
    CompletableFuture<ModifyGatewayFileShareWatermarkResponse> modifyGatewayFileShareWatermark(ModifyGatewayFileShareWatermarkRequest request);

    /**
     * @param request the request parameters of ModifyStorageBundle  ModifyStorageBundleRequest
     * @return ModifyStorageBundleResponse
     */
    CompletableFuture<ModifyStorageBundleResponse> modifyStorageBundle(ModifyStorageBundleRequest request);

    /**
     * @param request the request parameters of OpenSgwService  OpenSgwServiceRequest
     * @return OpenSgwServiceResponse
     */
    CompletableFuture<OpenSgwServiceResponse> openSgwService(OpenSgwServiceRequest request);

    /**
     * @param request the request parameters of RemoveSharesFromExpressSync  RemoveSharesFromExpressSyncRequest
     * @return RemoveSharesFromExpressSyncResponse
     */
    CompletableFuture<RemoveSharesFromExpressSyncResponse> removeSharesFromExpressSync(RemoveSharesFromExpressSyncRequest request);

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
    CompletableFuture<RestartFileSharesResponse> restartFileShares(RestartFileSharesRequest request);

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
    CompletableFuture<SetGatewayADInfoResponse> setGatewayADInfo(SetGatewayADInfoRequest request);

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
    CompletableFuture<SetGatewayDNSResponse> setGatewayDNS(SetGatewayDNSRequest request);

    /**
     * @param request the request parameters of SetGatewaySMBSecurityStrategy  SetGatewaySMBSecurityStrategyRequest
     * @return SetGatewaySMBSecurityStrategyResponse
     */
    CompletableFuture<SetGatewaySMBSecurityStrategyResponse> setGatewaySMBSecurityStrategy(SetGatewaySMBSecurityStrategyRequest request);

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
    CompletableFuture<TagResourcesResponse> tagResources(TagResourcesRequest request);

    /**
     * @param request the request parameters of TriggerGatewayRemoteSync  TriggerGatewayRemoteSyncRequest
     * @return TriggerGatewayRemoteSyncResponse
     */
    CompletableFuture<TriggerGatewayRemoteSyncResponse> triggerGatewayRemoteSync(TriggerGatewayRemoteSyncRequest request);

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
    CompletableFuture<UntagResourcesResponse> untagResources(UntagResourcesRequest request);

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
    CompletableFuture<UpdateGatewayBlockVolumeResponse> updateGatewayBlockVolume(UpdateGatewayBlockVolumeRequest request);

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
    CompletableFuture<UpdateGatewayFileShareResponse> updateGatewayFileShare(UpdateGatewayFileShareRequest request);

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
    CompletableFuture<UpgradeGatewayResponse> upgradeGateway(UpgradeGatewayRequest request);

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
    CompletableFuture<UploadGatewayLogResponse> uploadGatewayLog(UploadGatewayLogRequest request);

}
