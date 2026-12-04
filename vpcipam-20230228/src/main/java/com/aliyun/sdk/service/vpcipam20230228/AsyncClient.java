// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.vpcipam20230228;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.vpcipam20230228.models.*;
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
     * <li>Multi-account management in IPAM can only be performed by the IPAM delegated administrator of a resource directory.</li>
     * <li>The IPAM delegated administrator can select an IPAM instance in only one region for multi-account management. The total number of managed member accounts cannot exceed 1,000.
     * <notice>When the managed member is of the Folder type, the number of managed member accounts is calculated based on the number of resource directory member accounts contained in the folder.</notice></li>
     * <li>The types of managed members include Folder and Account:<ul>
     * <li>Folder: The IPAM delegated administrator can view the IP address usage of all resource directory member accounts under the folder in the region where IPAM takes effect.</li>
     * <li>Account: The IPAM delegated administrator can view the IP address usage of a specified resource directory account in the region where IPAM takes effect.</li>
     * </ul>
     * </li>
     * <li>Managed members are not allowed to share resource discovery with the IPAM delegated administrator. The IPAM delegated administrator is also not allowed to manage members that have already shared their resource discovery with the administrator.</li>
     * <li>After the IPAM delegated administrator adds a managed member for the first time, the IPAM trusted service for the resource directory is enabled.</li>
     * </ul>
     * 
     * @param request the request parameters of AddIpamMembers  AddIpamMembersRequest
     * @return AddIpamMembersResponse
     */
    CompletableFuture<AddIpamMembersResponse> addIpamMembers(AddIpamMembersRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before provisioning a CIDR block, ensure that you have created an IPAM pool. You can call <strong>CreateIpamPool</strong> to create a pool.</li>
     * <li>If the parent pool does not have a provisioned CIDR block, you cannot provision a CIDR block for the child pool.</li>
     * <li>If the parent pool has a provisioned CIDR block, you can provision a CIDR block for the child pool. The provisioned CIDR block must be a subset of the CIDR block provisioned for the parent pool.</li>
     * <li>If the parent pool has a provisioned CIDR block and a CIDR allocation, the CIDR block provisioned for the child pool cannot conflict with the existing CIDR allocation.</li>
     * <li>Requests to provision a CIDR block for a pool must be initiated from the IPAM hosted region.</li>
     * <li>The CIDR block provisioned for an IPAM pool cannot conflict with the CIDR blocks provisioned for other pools within the same scope.</li>
     * <li>The number of CIDR blocks that can be provisioned for a pool is limited. By default, a public IPv6 top-level pool supports up to 1 CIDR block, and other types of pools support up to 50 CIDR blocks.</li>
     * </ul>
     * 
     * @param request the request parameters of AddIpamPoolCidr  AddIpamPoolCidrRequest
     * @return AddIpamPoolCidrResponse
     */
    CompletableFuture<AddIpamPoolCidrResponse> addIpamPoolCidr(AddIpamPoolCidrRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>A specified resource discovery instance and an IPAM instance can have only one association. Duplicate associations are not allowed.</li>
     * </ul>
     * 
     * @param request the request parameters of AssociateIpamResourceDiscovery  AssociateIpamResourceDiscoveryRequest
     * @return AssociateIpamResourceDiscoveryResponse
     */
    CompletableFuture<AssociateIpamResourceDiscoveryResponse> associateIpamResourceDiscovery(AssociateIpamResourceDiscoveryRequest request);

    /**
     * @param request the request parameters of ChangeResourceGroup  ChangeResourceGroupRequest
     * @return ChangeResourceGroupResponse
     */
    CompletableFuture<ChangeResourceGroupResponse> changeResourceGroup(ChangeResourceGroupRequest request);

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <ul>
     * <li>Each Alibaba Cloud account can create only one IPAM instance in each region.</li>
     * <li>Currently, IPAM supports only the allocation of IPv4 addresses.</li>
     * <li>When you create an IPAM instance:<ul>
     * <li>If no custom resource discovery instance exists in the current region, the system automatically creates a default resource discovery instance and associates it with the IPAM instance.</li>
     * <li>If a custom resource discovery instance already exists in the current region, the system converts it into a default resource discovery instance and associates it with the IPAM instance.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of CreateIpam  CreateIpamRequest
     * @return CreateIpamResponse
     */
    CompletableFuture<CreateIpamResponse> createIpam(CreateIpamRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>By default, you can create a maximum of one public IPv6 top-level pool for each ISP type in each region.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateIpamPool  CreateIpamPoolRequest
     * @return CreateIpamPoolResponse
     */
    CompletableFuture<CreateIpamPoolResponse> createIpamPool(CreateIpamPoolRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Before you create a custom reserved CIDR block, ensure that you have created an IPAM pool and added a CIDR block to the pool. You can call the <strong>CreateIpamPool</strong> and <strong>AddIpamPoolCidr</strong> operations to create an IPAM pool and add a CIDR block to the pool, respectively.</li>
     * <li>When you specify the Cidr or CidrMask parameter to create a custom reserved CIDR block, the corresponding mask must fall within the range specified for the IPAM pool.</li>
     * <li>If the IPAM pool has a region attribute, the request to create a custom reserved CIDR block must be initiated from the region where the pool resides.</li>
     * <li>The custom reserved CIDR block to be created must not conflict with existing CIDR allocations in the IPAM pool.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateIpamPoolAllocation  CreateIpamPoolAllocationRequest
     * @return CreateIpamPoolAllocationResponse
     */
    CompletableFuture<CreateIpamPoolAllocationResponse> createIpamPoolAllocation(CreateIpamPoolAllocationRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Each Alibaba Cloud account supports only one resource discovery instance per region.</li>
     * <li>This API operation only supports creating custom resource discovery instances.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateIpamResourceDiscovery  CreateIpamResourceDiscoveryRequest
     * @return CreateIpamResourceDiscoveryResponse
     */
    CompletableFuture<CreateIpamResourceDiscoveryResponse> createIpamResourceDiscovery(CreateIpamResourceDiscoveryRequest request);

    /**
     * @param request the request parameters of CreateIpamScope  CreateIpamScopeRequest
     * @return CreateIpamScopeResponse
     */
    CompletableFuture<CreateIpamScopeResponse> createIpamScope(CreateIpamScopeRequest request);

    /**
     * <b>description</b> :
     * <h2>Before you begin</h2>
     * <ul>
     * <li>Before deleting an IPAM instance, ensure that all IPAM pools under the IPAM instance are deleted. You can call the <strong>DeleteIpamPool</strong> operation to delete IPAM pools.</li>
     * <li>Before deleting an IPAM instance, ensure that all newly created IPAM scopes under the IPAM instance are deleted. You can call the <strong>DeleteIpamScope</strong> operation to delete IPAM scopes.</li>
     * <li>Before deleting an IPAM instance, ensure that the default resource discovery instance under the IPAM instance is not shared.</li>
     * <li>Before deleting an IPAM instance, ensure that no shared resource discovery instances are associated with the IPAM instance.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteIpam  DeleteIpamRequest
     * @return DeleteIpamResponse
     */
    CompletableFuture<DeleteIpamResponse> deleteIpam(DeleteIpamRequest request);

    /**
     * <b>description</b> :
     * <h3>Usage notes</h3>
     * <ul>
     * <li>Before deleting a parent pool, ensure that all subpools under the parent pool have been deleted.</li>
     * <li>You cannot delete a parent pool if an effective region is configured for the parent pool and the parent pool has allocated IP addresses.</li>
     * <li>You cannot delete a subpool if an effective region is configured for the subpool and the subpool has allocated IP addresses.</li>
     * <li>You cannot delete a pool if the pool is shared.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteIpamPool  DeleteIpamPoolRequest
     * @return DeleteIpamPoolResponse
     */
    CompletableFuture<DeleteIpamPoolResponse> deleteIpamPool(DeleteIpamPoolRequest request);

    /**
     * @param request the request parameters of DeleteIpamPoolAllocation  DeleteIpamPoolAllocationRequest
     * @return DeleteIpamPoolAllocationResponse
     */
    CompletableFuture<DeleteIpamPoolAllocationResponse> deleteIpamPoolAllocation(DeleteIpamPoolAllocationRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>If CIDR blocks are preset in both the parent pool and the child pool, you must delete the CIDR block from the child pool before you delete the CIDR block from the parent pool.</li>
     * <li>If a CIDR block is preset only in the parent pool, you can directly delete the CIDR block from the parent pool.</li>
     * <li>If allocations are created under the preset CIDR block, you must delete the allocations before you delete the CIDR block.</li>
     * <li>Requests to delete a preset CIDR block from an IPAM pool must be initiated from the IPAM hosted region.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteIpamPoolCidr  DeleteIpamPoolCidrRequest
     * @return DeleteIpamPoolCidrResponse
     */
    CompletableFuture<DeleteIpamPoolCidrResponse> deleteIpamPoolCidr(DeleteIpamPoolCidrRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>You cannot delete a resource discovery instance that is shared.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteIpamResourceDiscovery  DeleteIpamResourceDiscoveryRequest
     * @return DeleteIpamResourceDiscoveryResponse
     */
    CompletableFuture<DeleteIpamResourceDiscoveryResponse> deleteIpamResourceDiscovery(DeleteIpamResourceDiscoveryRequest request);

    /**
     * <b>description</b> :
     * <h3>Usage notes</h3>
     * <ul>
     * <li>You cannot delete the two default IPAM scopes created by the system.</li>
     * <li>Before you delete a custom IPAM scope, make sure that all IPAM pools in the scope are deleted. You can call the <strong>DeleteIpamPool</strong> operation to delete IPAM pools.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteIpamScope  DeleteIpamScopeRequest
     * @return DeleteIpamScopeResponse
     */
    CompletableFuture<DeleteIpamScopeResponse> deleteIpamScope(DeleteIpamScopeRequest request);

    /**
     * @param request the request parameters of DissociateIpamResourceDiscovery  DissociateIpamResourceDiscoveryRequest
     * @return DissociateIpamResourceDiscoveryResponse
     */
    CompletableFuture<DissociateIpamResourceDiscoveryResponse> dissociateIpamResourceDiscovery(DissociateIpamResourceDiscoveryRequest request);

    /**
     * @param request the request parameters of GetIpamPoolAllocation  GetIpamPoolAllocationRequest
     * @return GetIpamPoolAllocationResponse
     */
    CompletableFuture<GetIpamPoolAllocationResponse> getIpamPoolAllocation(GetIpamPoolAllocationRequest request);

    /**
     * @param request the request parameters of GetIpamPoolNextAvailableCidr  GetIpamPoolNextAvailableCidrRequest
     * @return GetIpamPoolNextAvailableCidrResponse
     */
    CompletableFuture<GetIpamPoolNextAvailableCidrResponse> getIpamPoolNextAvailableCidr(GetIpamPoolNextAvailableCidrRequest request);

    /**
     * @param request the request parameters of GetVpcIpamServiceStatus  GetVpcIpamServiceStatusRequest
     * @return GetVpcIpamServiceStatusResponse
     */
    CompletableFuture<GetVpcIpamServiceStatusResponse> getVpcIpamServiceStatus(GetVpcIpamServiceStatusRequest request);

    /**
     * <b>description</b> :
     * <p>Supported query combinations:</p>
     * <ul>
     * <li><code>VpcId</code> only</li>
     * <li><code>VSwitchId</code> only</li>
     * <li><code>VpcId</code> + <code>VSwitchId</code></li>
     * <li><code>VpcId</code> + <code>CidrBlock</code></li>
     * <li><code>VSwitchId</code> + <code>CidrBlock</code></li>
     * <li><code>VpcId</code> + <code>VSwitchId</code> + <code>CidrBlock</code></li>
     * </ul>
     * 
     * @param request the request parameters of ListIpamDiscoveredIpAddresses  ListIpamDiscoveredIpAddressesRequest
     * @return ListIpamDiscoveredIpAddressesResponse
     */
    CompletableFuture<ListIpamDiscoveredIpAddressesResponse> listIpamDiscoveredIpAddresses(ListIpamDiscoveredIpAddressesRequest request);

    /**
     * @param request the request parameters of ListIpamDiscoveredResource  ListIpamDiscoveredResourceRequest
     * @return ListIpamDiscoveredResourceResponse
     */
    CompletableFuture<ListIpamDiscoveredResourceResponse> listIpamDiscoveredResource(ListIpamDiscoveredResourceRequest request);

    /**
     * @param request the request parameters of ListIpamMembers  ListIpamMembersRequest
     * @return ListIpamMembersResponse
     */
    CompletableFuture<ListIpamMembersResponse> listIpamMembers(ListIpamMembersRequest request);

    /**
     * @param request the request parameters of ListIpamPoolAllocations  ListIpamPoolAllocationsRequest
     * @return ListIpamPoolAllocationsResponse
     */
    CompletableFuture<ListIpamPoolAllocationsResponse> listIpamPoolAllocations(ListIpamPoolAllocationsRequest request);

    /**
     * @param request the request parameters of ListIpamPoolCidrs  ListIpamPoolCidrsRequest
     * @return ListIpamPoolCidrsResponse
     */
    CompletableFuture<ListIpamPoolCidrsResponse> listIpamPoolCidrs(ListIpamPoolCidrsRequest request);

    /**
     * @param request the request parameters of ListIpamPools  ListIpamPoolsRequest
     * @return ListIpamPoolsResponse
     */
    CompletableFuture<ListIpamPoolsResponse> listIpamPools(ListIpamPoolsRequest request);

    /**
     * @param request the request parameters of ListIpamResourceCidrs  ListIpamResourceCidrsRequest
     * @return ListIpamResourceCidrsResponse
     */
    CompletableFuture<ListIpamResourceCidrsResponse> listIpamResourceCidrs(ListIpamResourceCidrsRequest request);

    /**
     * @param request the request parameters of ListIpamResourceDiscoveries  ListIpamResourceDiscoveriesRequest
     * @return ListIpamResourceDiscoveriesResponse
     */
    CompletableFuture<ListIpamResourceDiscoveriesResponse> listIpamResourceDiscoveries(ListIpamResourceDiscoveriesRequest request);

    /**
     * @param request the request parameters of ListIpamResourceDiscoveryAssociations  ListIpamResourceDiscoveryAssociationsRequest
     * @return ListIpamResourceDiscoveryAssociationsResponse
     */
    CompletableFuture<ListIpamResourceDiscoveryAssociationsResponse> listIpamResourceDiscoveryAssociations(ListIpamResourceDiscoveryAssociationsRequest request);

    /**
     * @param request the request parameters of ListIpamScopes  ListIpamScopesRequest
     * @return ListIpamScopesResponse
     */
    CompletableFuture<ListIpamScopesResponse> listIpamScopes(ListIpamScopesRequest request);

    /**
     * @param request the request parameters of ListIpams  ListIpamsRequest
     * @return ListIpamsResponse
     */
    CompletableFuture<ListIpamsResponse> listIpams(ListIpamsRequest request);

    /**
     * <b>description</b> :
     * <h3>Usage notes</h3>
     * <ul>
     * <li>You must specify at least <strong>ResourceId.N</strong> or <strong>Tag.N</strong> (<strong>Tag.N.Key</strong> and <strong>Tag.N.Value</strong>) in a request to identify the resources to query.</li>
     * <li><strong>Tag.N</strong> is a resource tag that consists of a key-value pair. If you specify only <strong>Tag.N.Key</strong>, all tag values associated with the tag key are returned. An error is returned if you specify only <strong>Tag.N.Value</strong>.</li>
     * <li>If you specify both <strong>Tag.N</strong> and <strong>ResourceId.N</strong>, the query returns only the resources that are specified by <strong>ResourceId.N</strong> and are associated with all the specified tag key-value pairs.</li>
     * <li>If you specify multiple tag key-value pairs, the query returns only resources that are associated with all the specified key-value pairs.</li>
     * </ul>
     * 
     * @param request the request parameters of ListTagResources  ListTagResourcesRequest
     * @return ListTagResourcesResponse
     */
    CompletableFuture<ListTagResourcesResponse> listTagResources(ListTagResourcesRequest request);

    /**
     * @param request the request parameters of OpenVpcIpamService  OpenVpcIpamServiceRequest
     * @return OpenVpcIpamServiceResponse
     */
    CompletableFuture<OpenVpcIpamServiceResponse> openVpcIpamService(OpenVpcIpamServiceRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>After the IPAM delegated administrator removes the last managed member, the IPAM trusted service for the resource directory is disabled.</li>
     * </ul>
     * 
     * @param request the request parameters of RemoveIpamMembers  RemoveIpamMembersRequest
     * @return RemoveIpamMembersResponse
     */
    CompletableFuture<RemoveIpamMembersResponse> removeIpamMembers(RemoveIpamMembersRequest request);

    /**
     * <b>description</b> :
     * <h3><a href="#"></a>Usage notes</h3>
     * <p>Tags are used to classify instances. Each tag consists of a key-value pair. Before you use tags, take note of the following items:</p>
     * <ul>
     * <li>Each tag key that is added to an instance must be unique.</li>
     * <li>You cannot create tags without adding them to instances. All tags must be added to instances.</li>
     * <li>You can add at most 20 tags to each instance. Before you add a tag to an instance, the system automatically checks the number of existing tags. An error message is returned if the maximum number of tags is reached.</li>
     * </ul>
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
     * <ul>
     * <li>The managed region of an IPAM instance cannot be removed.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateIpam  UpdateIpamRequest
     * @return UpdateIpamResponse
     */
    CompletableFuture<UpdateIpamResponse> updateIpam(UpdateIpamRequest request);

    /**
     * @param request the request parameters of UpdateIpamPool  UpdateIpamPoolRequest
     * @return UpdateIpamPoolResponse
     */
    CompletableFuture<UpdateIpamPoolResponse> updateIpamPool(UpdateIpamPoolRequest request);

    /**
     * @param request the request parameters of UpdateIpamPoolAllocation  UpdateIpamPoolAllocationRequest
     * @return UpdateIpamPoolAllocationResponse
     */
    CompletableFuture<UpdateIpamPoolAllocationResponse> updateIpamPoolAllocation(UpdateIpamPoolAllocationRequest request);

    /**
     * @param request the request parameters of UpdateIpamResourceCidr  UpdateIpamResourceCidrRequest
     * @return UpdateIpamResourceCidrResponse
     */
    CompletableFuture<UpdateIpamResourceCidrResponse> updateIpamResourceCidr(UpdateIpamResourceCidrRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>You can add or remove operating regions only for custom resource discovery instances.</li>
     * <li>When you remove an operating region from a resource discovery instance, you cannot remove the managed region of the resource discovery instance.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateIpamResourceDiscovery  UpdateIpamResourceDiscoveryRequest
     * @return UpdateIpamResourceDiscoveryResponse
     */
    CompletableFuture<UpdateIpamResourceDiscoveryResponse> updateIpamResourceDiscovery(UpdateIpamResourceDiscoveryRequest request);

    /**
     * @param request the request parameters of UpdateIpamScope  UpdateIpamScopeRequest
     * @return UpdateIpamScopeResponse
     */
    CompletableFuture<UpdateIpamScopeResponse> updateIpamScope(UpdateIpamScopeRequest request);

}
