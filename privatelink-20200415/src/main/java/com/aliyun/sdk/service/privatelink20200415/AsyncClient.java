// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.privatelink20200415;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.privatelink20200415.models.*;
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
     * <ul>
     * <li>Before adding an account to the service whitelist, ensure that the endpoint service is in the <strong>Active</strong> state. You can call the <a href="https://help.aliyun.com/document_detail/469330.html">GetVpcEndpointServiceAttribute</a> operation to query the endpoint service status.</li>
     * <li>The <strong>AddUserToVpcEndpointService</strong> operation does not support concurrent additions of accounts to the service whitelist within the same Alibaba Cloud account.</li>
     * </ul>
     * 
     * @param request the request parameters of AddUserToVpcEndpointService  AddUserToVpcEndpointServiceRequest
     * @return AddUserToVpcEndpointServiceResponse
     */
    CompletableFuture<AddUserToVpcEndpointServiceResponse> addUserToVpcEndpointService(AddUserToVpcEndpointServiceRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>AddZoneToVpcEndpoint</strong> is an asynchronous operation. After you send a request, the system returns a request ID, but the endpoint zone has not been added yet. The system adds the zone in the background. You can call <a href="https://help.aliyun.com/document_detail/183560.html">ListVpcEndpointZones</a> to query the status of the endpoint zone:<ul>
     * <li>If the endpoint zone is in the <strong>Creating</strong> state, the endpoint zone is being added.</li>
     * <li>If you can find the zone in the endpoint, the endpoint zone has been added.</li>
     * </ul>
     * </li>
     * <li><strong>AddZoneToVpcEndpoint</strong> does not support concurrently adding zones to the same endpoint instance.</li>
     * </ul>
     * 
     * @param request the request parameters of AddZoneToVpcEndpoint  AddZoneToVpcEndpointRequest
     * @return AddZoneToVpcEndpointResponse
     */
    CompletableFuture<AddZoneToVpcEndpointResponse> addZoneToVpcEndpoint(AddZoneToVpcEndpointRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before you add a service resource to an endpoint service, make sure that the endpoint service is in the <strong>Active</strong> state. You can call the <a href="https://help.aliyun.com/document_detail/469330.html">GetVpcEndpointServiceAttribute</a> operation to query the endpoint service status.</li>
     * <li>The <strong>AttachResourceToVpcEndpointService</strong> operation does not support concurrently adding service resources to the same endpoint service instance.</li>
     * </ul>
     * 
     * @param request the request parameters of AttachResourceToVpcEndpointService  AttachResourceToVpcEndpointServiceRequest
     * @return AttachResourceToVpcEndpointServiceResponse
     */
    CompletableFuture<AttachResourceToVpcEndpointServiceResponse> attachResourceToVpcEndpointService(AttachResourceToVpcEndpointServiceRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>AttachSecurityGroupToVpcEndpoint</strong> is an asynchronous operation. After you send a request, the system returns a request ID, but the operation is still being performed in the background. You can call <a href="https://help.aliyun.com/document_detail/183558.html">ListVpcEndpoints</a> to query the status of the endpoint:<ul>
     * <li>If the endpoint is in the <strong>Pending</strong> state, the endpoint is being added.</li>
     * <li>If the endpoint is in the <strong>Active</strong> state, the endpoint is added.</li>
     * </ul>
     * </li>
     * <li><strong>AttachSecurityGroupToVpcEndpoint</strong> does not support concurrently adding the same endpoint instance to a security group.</li>
     * </ul>
     * 
     * @param request the request parameters of AttachSecurityGroupToVpcEndpoint  AttachSecurityGroupToVpcEndpointRequest
     * @return AttachSecurityGroupToVpcEndpointResponse
     */
    CompletableFuture<AttachSecurityGroupToVpcEndpointResponse> attachSecurityGroupToVpcEndpoint(AttachSecurityGroupToVpcEndpointRequest request);

    /**
     * @param request the request parameters of ChangeResourceGroup  ChangeResourceGroupRequest
     * @return ChangeResourceGroupResponse
     */
    CompletableFuture<ChangeResourceGroupResponse> changeResourceGroup(ChangeResourceGroupRequest request);

    /**
     * @param request the request parameters of CheckProductOpen  CheckProductOpenRequest
     * @return CheckProductOpenResponse
     */
    CompletableFuture<CheckProductOpenResponse> checkProductOpen(CheckProductOpenRequest request);

    /**
     * <b>description</b> :
     * <p>The <strong>CreateVpcEndpoint</strong> operation is asynchronous. The system returns an instance ID, but the endpoint is not yet created and background tasks are still in progress. You can call the <a href="https://help.aliyun.com/document_detail/469349.html">GetVpcEndpointAttribute</a> operation to query the creation status of the endpoint:</p>
     * <ul>
     * <li>If the endpoint is in the <strong>Creating</strong> state, the endpoint is being created.</li>
     * <li>If the endpoint is in the <strong>Active</strong> state, the endpoint is created.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateVpcEndpoint  CreateVpcEndpointRequest
     * @return CreateVpcEndpointResponse
     */
    CompletableFuture<CreateVpcEndpointResponse> createVpcEndpoint(CreateVpcEndpointRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before you create an endpoint service, make sure that you have created a load balancing resource that supports PrivateLink. For more information, see <a href="https://help.aliyun.com/document_detail/174064.html">Create a load balancer instance</a>.</li>
     * <li><strong>CreateVpcEndpointService</strong> is an asynchronous operation. After a request is sent, the system returns an instance ID while the endpoint service is being created as a background node. You can invoke <a href="https://help.aliyun.com/document_detail/183542.html">GetVpcEndpointServiceAttribute</a> to query the creation status of the endpoint service:<ul>
     * <li>If the endpoint service is in the <strong>Creating</strong> state, the endpoint service is being created.</li>
     * <li>If the endpoint service is in the <strong>Active</strong> state, the endpoint service is created.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of CreateVpcEndpointService  CreateVpcEndpointServiceRequest
     * @return CreateVpcEndpointServiceResponse
     */
    CompletableFuture<CreateVpcEndpointServiceResponse> createVpcEndpointService(CreateVpcEndpointServiceRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before deleting an endpoint, delete the zones that have been added to the endpoint.</li>
     * <li><strong>DeleteVpcEndpoint</strong> is an asynchronous operation. After you send a request, the system returns a request ID, but the endpoint is not yet deleted. The deletion task continues to run in the background. You can call <a href="https://help.aliyun.com/document_detail/469349.html">GetVpcEndpointAttribute</a> to query the deletion status of the endpoint:<ul>
     * <li>If the endpoint is in the <strong>Deleting</strong> state, the endpoint is being deleted.</li>
     * <li>If the specified endpoint cannot be found, the endpoint is deleted.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of DeleteVpcEndpoint  DeleteVpcEndpointRequest
     * @return DeleteVpcEndpointResponse
     */
    CompletableFuture<DeleteVpcEndpointResponse> deleteVpcEndpoint(DeleteVpcEndpointRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before you delete an endpoint service, disconnect endpoint connections and remove service resources.</li>
     * <li><strong>DeleteVpcEndpointService</strong> is an asynchronous operation. After a request is sent, the system returns a request ID and runs the task in the background. You can call <a href="https://help.aliyun.com/document_detail/183542.html">GetVpcEndpointServiceAttribute</a> to query the deletion status of the endpoint service:<ul>
     * <li>If the endpoint service is in the <strong>Deleting</strong> state, the endpoint service is being deleted.</li>
     * <li>If the endpoint service cannot be found, the endpoint service is deleted.</li>
     * </ul>
     * </li>
     * <li><strong>DeleteVpcEndpointService</strong> does not support concurrent deletion of endpoint services within the same Alibaba Cloud account.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteVpcEndpointService  DeleteVpcEndpointServiceRequest
     * @return DeleteVpcEndpointServiceResponse
     */
    CompletableFuture<DeleteVpcEndpointServiceResponse> deleteVpcEndpointService(DeleteVpcEndpointServiceRequest request);

    /**
     * @param request the request parameters of DescribeRegions  DescribeRegionsRequest
     * @return DescribeRegionsResponse
     */
    CompletableFuture<DescribeRegionsResponse> describeRegions(DescribeRegionsRequest request);

    /**
     * @param request the request parameters of DescribeZones  DescribeZonesRequest
     * @return DescribeZonesResponse
     */
    CompletableFuture<DescribeZonesResponse> describeZones(DescribeZonesRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before you remove a service resource from an endpoint service, make sure that the endpoint service is in the <strong>Active</strong> state. You can call the <a href="https://help.aliyun.com/document_detail/469330.html">GetVpcEndpointServiceAttribute</a> operation to query the endpoint service status.</li>
     * <li>The <strong>DetachResourceFromVpcEndpointService</strong> operation does not support concurrent removal of service resources from the same endpoint service instance.</li>
     * </ul>
     * 
     * @param request the request parameters of DetachResourceFromVpcEndpointService  DetachResourceFromVpcEndpointServiceRequest
     * @return DetachResourceFromVpcEndpointServiceResponse
     */
    CompletableFuture<DetachResourceFromVpcEndpointServiceResponse> detachResourceFromVpcEndpointService(DetachResourceFromVpcEndpointServiceRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><p><strong>DetachSecurityGroupFromVpcEndpoint</strong> is an asynchronous operation. After a request is sent, the system returns a request ID, but the endpoint has not yet been removed from the security group. The removal task continues in the background. You can call <a href="https://help.aliyun.com/document_detail/183558.html">ListVpcEndpoints</a> to query the removal status of the endpoint:</p>
     * <ul>
     * <li>If the endpoint is in the <strong>Pending</strong> state, the endpoint is being removed.</li>
     * <li>If the endpoint cannot be found in the security group, the endpoint has been removed.</li>
     * </ul>
     * </li>
     * <li><p><strong>DetachSecurityGroupFromVpcEndpoint</strong> does not support concurrently removing the same endpoint instance from a security group.</p>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of DetachSecurityGroupFromVpcEndpoint  DetachSecurityGroupFromVpcEndpointRequest
     * @return DetachSecurityGroupFromVpcEndpointResponse
     */
    CompletableFuture<DetachSecurityGroupFromVpcEndpointResponse> detachSecurityGroupFromVpcEndpoint(DetachSecurityGroupFromVpcEndpointRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>DisableVpcEndpointConnection</strong> is an asynchronous operation. After a request is sent, the system returns a request ID and runs the task in the background. You can call the <a href="https://help.aliyun.com/document_detail/183568.html">GetVpcEndpointAttribute</a> operation to query the state of the endpoint connection.<ul>
     * <li>If the endpoint connection is in the <strong>Disconnecting</strong> state, the endpoint is being disconnected from the endpoint service.</li>
     * <li>If the endpoint connection is in the <strong>Disconnected</strong> state, the endpoint is disconnected from the endpoint service.</li>
     * </ul>
     * </li>
     * <li>You cannot repeatedly call the <strong>DisableVpcEndpointConnection</strong> operation to allow an endpoint service to reject a connection request from an endpoint within a specified period of time.</li>
     * </ul>
     * 
     * @param request the request parameters of DisableVpcEndpointConnection  DisableVpcEndpointConnectionRequest
     * @return DisableVpcEndpointConnectionResponse
     */
    CompletableFuture<DisableVpcEndpointConnectionResponse> disableVpcEndpointConnection(DisableVpcEndpointConnectionRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>You can call this operation only when the endpoint connection is in the <strong>Connected</strong> state and the endpoint zone is in the <strong>Connected</strong> or <strong>Migrated</strong> state.</li>
     * <li><strong>DisableVpcEndpointZoneConnection</strong> is an asynchronous operation. After a request is sent, the system returns a request ID, but the disconnection of the endpoint zone connection is not yet complete and the task continues to run in the background. You can call <a href="https://help.aliyun.com/document_detail/183560.html">ListVpcEndpointZones</a> to query the connection status of the endpoint zone:<ul>
     * <li>If the endpoint zone is in the <strong>Disconnecting</strong> state, the connection is being disconnected.</li>
     * <li>If the endpoint zone is in the <strong>Disconnected</strong> state, the connection is disconnected.</li>
     * </ul>
     * </li>
     * <li><strong>DisableVpcEndpointZoneConnection</strong> does not support concurrent disconnection requests for the same endpoint instance in the same zone.</li>
     * </ul>
     * 
     * @param request the request parameters of DisableVpcEndpointZoneConnection  DisableVpcEndpointZoneConnectionRequest
     * @return DisableVpcEndpointZoneConnectionResponse
     */
    CompletableFuture<DisableVpcEndpointZoneConnectionResponse> disableVpcEndpointZoneConnection(DisableVpcEndpointZoneConnectionRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>EnableVpcEndpointConnection</strong> is an asynchronous operation. After a request is sent, the system returns a request ID, but the endpoint service connection is not yet established and the connection node is still running in the background. You can invoke the <a href="https://help.aliyun.com/document_detail/183568.html">GetVpcEndpointAttribute</a> operation to query the endpoint service connection status:<ul>
     * <li>If the connection is in the <strong>Connecting</strong> state, the endpoint service connection is being established.</li>
     * <li>If the connection is in the <strong>Connected</strong> state, the endpoint service connection is established.</li>
     * </ul>
     * </li>
     * <li><strong>EnableVpcEndpointConnection</strong> does not support concurrent requests to accept endpoint connections within the same Alibaba Cloud account.</li>
     * </ul>
     * 
     * @param request the request parameters of EnableVpcEndpointConnection  EnableVpcEndpointConnectionRequest
     * @return EnableVpcEndpointConnectionResponse
     */
    CompletableFuture<EnableVpcEndpointConnectionResponse> enableVpcEndpointConnection(EnableVpcEndpointConnectionRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>You can call this operation only when the state of the endpoint is <strong>Connected</strong> and the state of the associated zone is <strong>Disconnected</strong>.</li>
     * <li><strong>EnableVpcEndpointZoneConnection</strong> is an asynchronous operation. After you send a request, the system returns a request ID and runs the task in the background. You can call the <a href="https://help.aliyun.com/document_detail/183560.html">ListVpcEndpointZones</a> operation to check whether the endpoint service accepts a connection request from the endpoint in the associated zone.<ul>
     * <li>If the zone is in the <strong>Connecting</strong> state, the endpoint service is accepting the connection request from the endpoint.</li>
     * <li>If the zone is in the <strong>Connected</strong> state, the endpoint service has accepted the connection request from the endpoint.</li>
     * </ul>
     * </li>
     * <li>You cannot repeatedly call the <strong>EnableVpcEndpointZoneConnection</strong> operation to allow an endpoint service to accept a connection request from an endpoint in the associated zone within a specified period of time.</li>
     * </ul>
     * 
     * @param request the request parameters of EnableVpcEndpointZoneConnection  EnableVpcEndpointZoneConnectionRequest
     * @return EnableVpcEndpointZoneConnectionResponse
     */
    CompletableFuture<EnableVpcEndpointZoneConnectionResponse> enableVpcEndpointZoneConnection(EnableVpcEndpointZoneConnectionRequest request);

    /**
     * @param request the request parameters of GetVpcEndpointAttribute  GetVpcEndpointAttributeRequest
     * @return GetVpcEndpointAttributeResponse
     */
    CompletableFuture<GetVpcEndpointAttributeResponse> getVpcEndpointAttribute(GetVpcEndpointAttributeRequest request);

    /**
     * @param request the request parameters of GetVpcEndpointServiceAttribute  GetVpcEndpointServiceAttributeRequest
     * @return GetVpcEndpointServiceAttributeResponse
     */
    CompletableFuture<GetVpcEndpointServiceAttributeResponse> getVpcEndpointServiceAttribute(GetVpcEndpointServiceAttributeRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Specify at least <strong>ResourceId.N</strong> or <strong>Tag.N</strong> (<strong>Tag.N.Key</strong> and <strong>Tag.N.Value</strong>) in the request to determine the objects to query.</li>
     * <li><strong>Tag.N</strong> is a tag of a resource and consists of a key-value pair. If you specify only <strong>Tag.N.Key</strong>, all tag values associated with the tag key are returned. If you specify only <strong>Tag.N.Value</strong>, an error is returned.</li>
     * <li>If you specify both <strong>Tag.N</strong> and <strong>ResourceId.N</strong> to filter tags, <strong>ResourceId.N</strong> must match all specified tag key-value pairs.</li>
     * <li>If you specify multiple tag key-value pairs, the resources that contain all specified key-value pairs are returned.</li>
     * </ul>
     * 
     * @param request the request parameters of ListTagResources  ListTagResourcesRequest
     * @return ListTagResourcesResponse
     */
    CompletableFuture<ListTagResourcesResponse> listTagResources(ListTagResourcesRequest request);

    /**
     * @param request the request parameters of ListVpcEndpointConnections  ListVpcEndpointConnectionsRequest
     * @return ListVpcEndpointConnectionsResponse
     */
    CompletableFuture<ListVpcEndpointConnectionsResponse> listVpcEndpointConnections(ListVpcEndpointConnectionsRequest request);

    /**
     * @param request the request parameters of ListVpcEndpointSecurityGroups  ListVpcEndpointSecurityGroupsRequest
     * @return ListVpcEndpointSecurityGroupsResponse
     */
    CompletableFuture<ListVpcEndpointSecurityGroupsResponse> listVpcEndpointSecurityGroups(ListVpcEndpointSecurityGroupsRequest request);

    /**
     * @param request the request parameters of ListVpcEndpointServiceResources  ListVpcEndpointServiceResourcesRequest
     * @return ListVpcEndpointServiceResourcesResponse
     */
    CompletableFuture<ListVpcEndpointServiceResourcesResponse> listVpcEndpointServiceResources(ListVpcEndpointServiceResourcesRequest request);

    /**
     * @param request the request parameters of ListVpcEndpointServiceUsers  ListVpcEndpointServiceUsersRequest
     * @return ListVpcEndpointServiceUsersResponse
     */
    CompletableFuture<ListVpcEndpointServiceUsersResponse> listVpcEndpointServiceUsers(ListVpcEndpointServiceUsersRequest request);

    /**
     * @param request the request parameters of ListVpcEndpointServices  ListVpcEndpointServicesRequest
     * @return ListVpcEndpointServicesResponse
     */
    CompletableFuture<ListVpcEndpointServicesResponse> listVpcEndpointServices(ListVpcEndpointServicesRequest request);

    /**
     * @param request the request parameters of ListVpcEndpointServicesByEndUser  ListVpcEndpointServicesByEndUserRequest
     * @return ListVpcEndpointServicesByEndUserResponse
     */
    CompletableFuture<ListVpcEndpointServicesByEndUserResponse> listVpcEndpointServicesByEndUser(ListVpcEndpointServicesByEndUserRequest request);

    /**
     * @param request the request parameters of ListVpcEndpointZones  ListVpcEndpointZonesRequest
     * @return ListVpcEndpointZonesResponse
     */
    CompletableFuture<ListVpcEndpointZonesResponse> listVpcEndpointZones(ListVpcEndpointZonesRequest request);

    /**
     * @param request the request parameters of ListVpcEndpoints  ListVpcEndpointsRequest
     * @return ListVpcEndpointsResponse
     */
    CompletableFuture<ListVpcEndpointsResponse> listVpcEndpoints(ListVpcEndpointsRequest request);

    /**
     * <b>description</b> :
     * <p>This operation is used only to enable PrivateLink for the first time. Before you call this operation, call CheckProductOpen to query the activation status. If Success is true, the service is already enabled and you do not need to call this operation again. If you call this operation for an account that has already enabled the service, the OrderOpend error is returned.</p>
     * 
     * @param request the request parameters of OpenPrivateLinkService  OpenPrivateLinkServiceRequest
     * @return OpenPrivateLinkServiceResponse
     */
    CompletableFuture<OpenPrivateLinkServiceResponse> openPrivateLinkService(OpenPrivateLinkServiceRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before removing a user from the service whitelist, make sure that the endpoint service is in the <strong>Active</strong> state. You can invoke the <a href="https://help.aliyun.com/document_detail/469330.html">GetVpcEndpointServiceAttribute</a> operation to query the endpoint service status.</li>
     * <li>The <strong>RemoveUserFromVpcEndpointService</strong> operation does not support concurrent requests to remove users from the service whitelist of the same endpoint service.</li>
     * </ul>
     * 
     * @param request the request parameters of RemoveUserFromVpcEndpointService  RemoveUserFromVpcEndpointServiceRequest
     * @return RemoveUserFromVpcEndpointServiceResponse
     */
    CompletableFuture<RemoveUserFromVpcEndpointServiceResponse> removeUserFromVpcEndpointService(RemoveUserFromVpcEndpointServiceRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>RemoveZoneFromVpcEndpoint</strong> is an asynchronous operation. After a request is sent, the system returns a request ID and runs the task in the background. You can call the <a href="https://help.aliyun.com/document_detail/183560.html">ListVpcEndpointZones</a> operation to check whether the zone of the endpoint is deleted.<ul>
     * <li>If the zone of the endpoint is in the <strong>Deleting</strong> state, the zone is being deleted.</li>
     * <li>If the zone cannot be queried, the zone is deleted.</li>
     * </ul>
     * </li>
     * <li>You cannot repeatedly call the <strong>RemoveZoneFromVpcEndpoint</strong> operation to delete a zone of an endpoint within a specified period of time.</li>
     * </ul>
     * 
     * @param request the request parameters of RemoveZoneFromVpcEndpoint  RemoveZoneFromVpcEndpointRequest
     * @return RemoveZoneFromVpcEndpointResponse
     */
    CompletableFuture<RemoveZoneFromVpcEndpointResponse> removeZoneFromVpcEndpoint(RemoveZoneFromVpcEndpointRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>You can add up to 20 tags to an instance. Before you add tags to a resource, Alibaba Cloud checks the number of existing tags of the resource. If the maximum number is reached, an error message is returned.</p>
     * </blockquote>
     * 
     * @param request the request parameters of TagResources  TagResourcesRequest
     * @return TagResourcesResponse
     */
    CompletableFuture<TagResourcesResponse> tagResources(TagResourcesRequest request);

    /**
     * @param request the request parameters of UntagResources  UntagResourcesRequest
     * @return UntagResourcesResponse
     */
    CompletableFuture<UntagResourcesResponse> untagResources(UntagResourcesRequest request);

    /**
     * <b>description</b> :
     * <p>The <strong>UpdateVpcEndpointAttribute</strong> operation does not support concurrent modification of endpoint attributes under the same Alibaba Cloud account.</p>
     * 
     * @param request the request parameters of UpdateVpcEndpointAttribute  UpdateVpcEndpointAttributeRequest
     * @return UpdateVpcEndpointAttributeResponse
     */
    CompletableFuture<UpdateVpcEndpointAttributeResponse> updateVpcEndpointAttribute(UpdateVpcEndpointAttributeRequest request);

    /**
     * <b>description</b> :
     * <p>The <strong>UpdateVpcEndpointConnectionAttribute</strong> operation does not support concurrent modifications of the endpoint connection bandwidth within the same Alibaba Cloud account (primary account).</p>
     * 
     * @param request the request parameters of UpdateVpcEndpointConnectionAttribute  UpdateVpcEndpointConnectionAttributeRequest
     * @return UpdateVpcEndpointConnectionAttributeResponse
     */
    CompletableFuture<UpdateVpcEndpointConnectionAttributeResponse> updateVpcEndpointConnectionAttribute(UpdateVpcEndpointConnectionAttributeRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before you modify the attributes of an endpoint service, make sure that the endpoint service is in the <strong>Active</strong> state. You can call the <a href="https://help.aliyun.com/document_detail/469330.html">GetVpcEndpointServiceAttribute</a> operation to query the endpoint service status.</li>
     * <li>The <strong>UpdateVpcEndpointServiceAttribute</strong> operation does not support concurrent modification of endpoint service attributes within the same Alibaba Cloud account.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateVpcEndpointServiceAttribute  UpdateVpcEndpointServiceAttributeRequest
     * @return UpdateVpcEndpointServiceAttributeResponse
     */
    CompletableFuture<UpdateVpcEndpointServiceAttributeResponse> updateVpcEndpointServiceAttribute(UpdateVpcEndpointServiceAttributeRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before you modify the properties of a service resource, ensure that the endpoint service is in the <strong>Active</strong> state. You can call the <a href="https://help.aliyun.com/document_detail/469330.html">GetVpcEndpointServiceAttribute</a> operation to query the status of the endpoint service.</li>
     * <li>The <strong>UpdateVpcEndpointServiceResourceAttribute</strong> operation does not support concurrent modifications to the properties of service resources that belong to the same endpoint service.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateVpcEndpointServiceResourceAttribute  UpdateVpcEndpointServiceResourceAttributeRequest
     * @return UpdateVpcEndpointServiceResourceAttributeResponse
     */
    CompletableFuture<UpdateVpcEndpointServiceResourceAttributeResponse> updateVpcEndpointServiceResourceAttribute(UpdateVpcEndpointServiceResourceAttributeRequest request);

    /**
     * <b>description</b> :
     * <h3>Prerequisites</h3>
     * <p>By default, the feature of modifying a service resource of a zone to which an endpoint connection belongs is unavailable. To use this feature, log on to the <a href="https://quotas.console.aliyun.com/white-list-products/privatelink/quotas">Quota Center console</a>. Click Whitelist Quotas in the left-side navigation pane and click PrivateLink in the Networking section. On the page that appears, search for <code>privatelink_whitelist/svc_res_mgt_uat</code> and click Apply in the Actions column.</p>
     * <h3>Usage notes</h3>
     * <ul>
     * <li>If the endpoint connection is in the <strong>Disconnected</strong> state, you can manually allocate the service resource in the zone.</li>
     * <li>If the endpoint connection is in the <strong>Connected</strong> state, you can manually migrate the service resource in the zone. In this case, the connection might be interrupted.</li>
     * <li><strong>UpdateVpcEndpointZoneConnectionResourceAttribute</strong> is an asynchronous operation. After a request is sent, the system returns a request ID and runs the task in the background. You can call the <a href="https://help.aliyun.com/document_detail/469330.html">GetVpcEndpointServiceAttribute</a> operation to check whether the service resource is modified.<ul>
     * <li>If the endpoint service is in the <strong>Pending</strong> state, the service resource is being modified.</li>
     * <li>If the endpoint service is in the <strong>Active</strong> state, the service resource is modified.</li>
     * </ul>
     * </li>
     * <li>You cannot repeatedly call the <strong>UpdateVpcEndpointZoneConnectionResourceAttribute</strong> operation to modify a service resource in the zone to which an endpoint connection belongs within a specified period of time.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateVpcEndpointZoneConnectionResourceAttribute  UpdateVpcEndpointZoneConnectionResourceAttributeRequest
     * @return UpdateVpcEndpointZoneConnectionResourceAttributeResponse
     */
    CompletableFuture<UpdateVpcEndpointZoneConnectionResourceAttributeResponse> updateVpcEndpointZoneConnectionResourceAttribute(UpdateVpcEndpointZoneConnectionResourceAttributeRequest request);

}
