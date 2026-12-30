// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.epg20260715;

import com.aliyun.core.http.*;
import com.aliyun.sdk.service.epg20260715.models.*;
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
        this.product = "EPG";
        this.version = "2026-07-15";
        this.endpointRule = "regional";
        this.endpointMap = new java.util.HashMap<>();
        this.REQUEST = TeaRequest.create().setProduct(product).setEndpointRule(endpointRule).setEndpointMap(endpointMap).setVersion(version);
    }

    @Override
    public void close() {
        this.handler.close();
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation to add IP addresses to an egress proxy IP address pool, note the following:</p>
     * <ul>
     * <li>You can add IP addresses only when the egress proxy IP address pool is in the <strong>Available</strong> state.</li>
     * <li>The type of the IP addresses to be added must match the address type (AddressType) of the IP address pool:<ul>
     * <li>If the IP address pool uses private addresses (Intranet), you can add private IPv4 addresses in a vSwitch by specifying PrivateIpv4Address, or automatically allocate private IPv4 addresses by specifying IpCount.</li>
     * <li>If the IP address pool uses public addresses (Internet), you can add elastic IP addresses (EIPs) by specifying EipAllocationId.</li>
     * </ul>
     * </li>
     * <li>The IP addresses to be added must not duplicate existing IP addresses in the IP address pool, and must be unique within the same request.</li>
     * <li>The <strong>AddIpAddressesToEgressProxyIpPool</strong> operation is asynchronous. After the operation is called, the IP addresses are not immediately added, and the system continues to process the addition task in the background. You can call <strong>GetEgressProxyIpPoolAttribute</strong> to query the status of the egress proxy IP address pool:<ul>
     * <li>If the egress proxy IP address pool is in the <strong>Configuring</strong> state, the configuration change is in progress.</li>
     * <li>If the egress proxy IP address pool is in the <strong>Available</strong> state, the IP addresses are added.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of AddIpAddressesToEgressProxyIpPool  AddIpAddressesToEgressProxyIpPoolRequest
     * @return AddIpAddressesToEgressProxyIpPoolResponse
     */
    @Override
    public CompletableFuture<AddIpAddressesToEgressProxyIpPoolResponse> addIpAddressesToEgressProxyIpPool(AddIpAddressesToEgressProxyIpPoolRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("AddIpAddressesToEgressProxyIpPool").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(AddIpAddressesToEgressProxyIpPoolResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<AddIpAddressesToEgressProxyIpPoolResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation to attach egress rule groups to an egress proxy configuration, note the following items:</p>
     * <ul>
     * <li>This operation attaches one or more egress rule groups to a specified egress configuration and specifies the priority of each egress rule group in the egress configuration.</li>
     * <li>The <strong>AttachEgressProxyRuleGroupsToConfiguration</strong> operation is asynchronous. After the request is sent, the system returns a response, but the egress rule groups are not yet attached. The attachment task is still running in the background. You can call GetEgressProxyConfigurationAttribute to query the status of the egress configuration:<ul>
     * <li>If the egress configuration is in the <strong>Configuring</strong> state, the configuration is being updated.</li>
     * <li>If the egress configuration is in the <strong>Available</strong> state, the attachment is successful.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of AttachEgressProxyRuleGroupsToConfiguration  AttachEgressProxyRuleGroupsToConfigurationRequest
     * @return AttachEgressProxyRuleGroupsToConfigurationResponse
     */
    @Override
    public CompletableFuture<AttachEgressProxyRuleGroupsToConfigurationResponse> attachEgressProxyRuleGroupsToConfiguration(AttachEgressProxyRuleGroupsToConfigurationRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("AttachEgressProxyRuleGroupsToConfiguration").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(AttachEgressProxyRuleGroupsToConfigurationResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<AttachEgressProxyRuleGroupsToConfigurationResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Take note of the following when you call this operation to create an egress proxy configuration:</p>
     * <ul>
     * <li>The <strong>CreateEgressProxyConfiguration</strong> operation is asynchronous. The system returns the ID of the egress proxy configuration, but the configuration is not yet created. The creation task is still running in the background. You can call GetEgressProxyConfigurationAttribute to query the status of the egress proxy configuration:<ul>
     * <li>If the egress proxy configuration is in the <strong>Provisioning</strong> state, the configuration is being created.</li>
     * <li>If the egress proxy configuration is in the <strong>Available</strong> state, the configuration is created.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of CreateEgressProxyConfiguration  CreateEgressProxyConfigurationRequest
     * @return CreateEgressProxyConfigurationResponse
     */
    @Override
    public CompletableFuture<CreateEgressProxyConfigurationResponse> createEgressProxyConfiguration(CreateEgressProxyConfigurationRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateEgressProxyConfiguration").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateEgressProxyConfigurationResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateEgressProxyConfigurationResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>The <strong>CreateEgressProxyGateway</strong> operation is asynchronous. After you call this operation, the system returns an instance ID, but the egress proxy gateway instance is not yet created and the creation task is still running in the background. You can call GetEgressProxyGatewayAttribute to query the creation status of the egress proxy gateway instance:</p>
     * <ul>
     * <li>When the egress proxy gateway instance is in the <strong>Provisioning</strong> state, the instance is being created.</li>
     * <li>When the egress proxy gateway instance is in the <strong>Active</strong> state, the instance is created.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateEgressProxyGateway  CreateEgressProxyGatewayRequest
     * @return CreateEgressProxyGatewayResponse
     */
    @Override
    public CompletableFuture<CreateEgressProxyGatewayResponse> createEgressProxyGateway(CreateEgressProxyGatewayRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateEgressProxyGateway").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateEgressProxyGatewayResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateEgressProxyGatewayResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation to create an egress proxy IP pool under a specified egress proxy gateway, take note of the following items:</p>
     * <ul>
     * <li>The address type (AddressType) of the egress proxy IP pool cannot be modified after creation. If the value is set to private network address (Intranet), only private network IPv4 addresses in a vSwitch are supported. If the value is set to public IP address (Internet), only elastic IP addresses (EIPs) are supported.</li>
     * <li>If the scheduling algorithm (Scheduler) is set to ConsistentHash, you must specify a hash factor (HashFactor). If the hash factor is set to HttpHeader, you must also specify the corresponding HTTP request header name.</li>
     * <li>The <strong>CreateEgressProxyIpPool</strong> operation is asynchronous. After you call this operation, the system returns an egress proxy IP pool ID, but the IP pool is not yet created and the creation task is still running in the background. You can call <strong>GetEgressProxyIpPoolAttribute</strong> to query the creation status of the egress proxy IP pool:<ul>
     * <li>If the egress proxy IP pool is in the <strong>Provisioning</strong> state, the IP pool is being created.</li>
     * <li>If the egress proxy IP pool is in the <strong>Available</strong> state, the IP pool is created.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of CreateEgressProxyIpPool  CreateEgressProxyIpPoolRequest
     * @return CreateEgressProxyIpPoolResponse
     */
    @Override
    public CompletableFuture<CreateEgressProxyIpPoolResponse> createEgressProxyIpPool(CreateEgressProxyIpPoolRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateEgressProxyIpPool").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateEgressProxyIpPoolResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateEgressProxyIpPoolResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation to create an egress rule group, take note of the following items:</p>
     * <ul>
     * <li>You can create egress rules in batches by effective phase (PreDns, PreRequest, and PostResponse) while creating the rule group.</li>
     * <li>Within the same effective phase of a rule group, the priority of rules cannot be duplicated. The priority value ranges from 1 to 1000. A smaller value indicates a higher priority.</li>
     * <li>This operation is asynchronous. The system returns the ID of the created egress rule group, but the rule group is not yet created. The creation task is still running in the background. You can call GetEgressProxyRuleGroupAttribute to query the status of the egress rule group:<ul>
     * <li>If the egress rule group is in the <strong>Provisioning</strong> state, the rule group is being created.</li>
     * <li>If the egress rule group is in the <strong>Available</strong> state, the rule group is created.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of CreateEgressProxyRuleGroup  CreateEgressProxyRuleGroupRequest
     * @return CreateEgressProxyRuleGroupResponse
     */
    @Override
    public CompletableFuture<CreateEgressProxyRuleGroupResponse> createEgressProxyRuleGroup(CreateEgressProxyRuleGroupRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateEgressProxyRuleGroup").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateEgressProxyRuleGroupResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateEgressProxyRuleGroupResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation to create multiple egress proxy rules in a specified egress rule group, note the following items:</p>
     * <ul>
     * <li>Egress rules are created in groups based on the effective phase (PreDns, PreRequest, and PostResponse).</li>
     * <li>Within the same effective phase of the same egress rule group, rule priorities cannot be duplicated.</li>
     * <li>Valid values for the priority range from 1 to 1000. A smaller value indicates a higher priority.</li>
     * <li>This operation is asynchronous. The system returns the IDs of the created egress rules, but the rules are not yet created. The creation task is still running in the background. You can call GetEgressProxyRuleGroupAttribute to query the status of the egress rule group:<ul>
     * <li>If the egress rule group is in the <strong>Provisioning</strong> state, the rules are being created.</li>
     * <li>If the egress rule group is in the <strong>Available</strong> state, the rules are created.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of CreateEgressProxyRules  CreateEgressProxyRulesRequest
     * @return CreateEgressProxyRulesResponse
     */
    @Override
    public CompletableFuture<CreateEgressProxyRulesResponse> createEgressProxyRules(CreateEgressProxyRulesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateEgressProxyRules").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateEgressProxyRulesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateEgressProxyRulesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DeleteEgressProxyConfiguration  DeleteEgressProxyConfigurationRequest
     * @return DeleteEgressProxyConfigurationResponse
     */
    @Override
    public CompletableFuture<DeleteEgressProxyConfigurationResponse> deleteEgressProxyConfiguration(DeleteEgressProxyConfigurationRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DeleteEgressProxyConfiguration").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteEgressProxyConfigurationResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteEgressProxyConfigurationResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li><code>EgressProxyGatewayId</code> is a required parameter used to specify the instance ID of the egress proxy gateway to delete.</li>
     * <li><code>ClientToken</code> is an optional parameter used to ensure the idempotence of the request.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteEgressProxyGateway  DeleteEgressProxyGatewayRequest
     * @return DeleteEgressProxyGatewayResponse
     */
    @Override
    public CompletableFuture<DeleteEgressProxyGatewayResponse> deleteEgressProxyGateway(DeleteEgressProxyGatewayRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DeleteEgressProxyGateway").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteEgressProxyGatewayResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteEgressProxyGatewayResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li><strong>EgressProxyIpPoolId</strong> is a required parameter. You must specify the ID of the egress proxy IP address pool to delete.</li>
     * <li><strong>ClientToken</strong> is an optional parameter used to ensure the idempotence of the request.</li>
     * <li><strong>DryRun</strong> is an optional parameter. Default value: <code>false</code>. If you set this parameter to <code>true</code>, the system only prechecks the request without actually performing the delete operation.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteEgressProxyIpPool  DeleteEgressProxyIpPoolRequest
     * @return DeleteEgressProxyIpPoolResponse
     */
    @Override
    public CompletableFuture<DeleteEgressProxyIpPoolResponse> deleteEgressProxyIpPool(DeleteEgressProxyIpPoolRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DeleteEgressProxyIpPool").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteEgressProxyIpPoolResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteEgressProxyIpPoolResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DeleteEgressProxyRuleGroup  DeleteEgressProxyRuleGroupRequest
     * @return DeleteEgressProxyRuleGroupResponse
     */
    @Override
    public CompletableFuture<DeleteEgressProxyRuleGroupResponse> deleteEgressProxyRuleGroup(DeleteEgressProxyRuleGroupRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DeleteEgressProxyRuleGroup").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteEgressProxyRuleGroupResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteEgressProxyRuleGroupResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DeleteEgressProxyRules  DeleteEgressProxyRulesRequest
     * @return DeleteEgressProxyRulesResponse
     */
    @Override
    public CompletableFuture<DeleteEgressProxyRulesResponse> deleteEgressProxyRules(DeleteEgressProxyRulesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DeleteEgressProxyRules").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteEgressProxyRulesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteEgressProxyRulesResponse> future = new CompletableFuture<>();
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
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DescribeRegions").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DescribeRegionsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DescribeRegionsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of DescribeZones  DescribeZonesRequest
     * @return DescribeZonesResponse
     */
    @Override
    public CompletableFuture<DescribeZonesResponse> describeZones(DescribeZonesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DescribeZones").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DescribeZonesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DescribeZonesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation to disassociate egress proxy rule groups from an egress proxy configuration, take note of the following items:</p>
     * <ul>
     * <li>This operation disassociates one or more egress proxy rule groups from a specified egress proxy configuration. After the disassociation, these egress proxy rule groups no longer take effect in the egress proxy configuration.</li>
     * <li>The <strong>DetachEgressProxyRuleGroupsFromConfiguration</strong> operation is asynchronous. After you send a request, the system returns a response, but the egress proxy rule groups are not immediately disassociated. The disassociation task is still running in the background. You can call the GetEgressProxyConfigurationAttribute operation to query the status of the egress proxy configuration:<ul>
     * <li>If the egress proxy configuration is in the <strong>Configuring</strong> state, the configuration is being updated.</li>
     * <li>If the egress proxy configuration is in the <strong>Available</strong> state, the disassociation is successful.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of DetachEgressProxyRuleGroupsFromConfiguration  DetachEgressProxyRuleGroupsFromConfigurationRequest
     * @return DetachEgressProxyRuleGroupsFromConfigurationResponse
     */
    @Override
    public CompletableFuture<DetachEgressProxyRuleGroupsFromConfigurationResponse> detachEgressProxyRuleGroupsFromConfiguration(DetachEgressProxyRuleGroupsFromConfigurationRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DetachEgressProxyRuleGroupsFromConfiguration").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DetachEgressProxyRuleGroupsFromConfigurationResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DetachEgressProxyRuleGroupsFromConfigurationResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p><em>GetEgressProxyConfigurationAttribute</em>* is a synchronous API operation. After you call this operation, it returns the details of the specified egress proxy configuration in real time.
     * You can determine the current status of the egress proxy configuration based on the returned <strong>Status</strong> parameter. For example, <strong>Provisioning</strong> indicates that the configuration is being created, and <strong>Available</strong> indicates that the configuration is created and available.</p>
     * 
     * @param request the request parameters of GetEgressProxyConfigurationAttribute  GetEgressProxyConfigurationAttributeRequest
     * @return GetEgressProxyConfigurationAttributeResponse
     */
    @Override
    public CompletableFuture<GetEgressProxyConfigurationAttributeResponse> getEgressProxyConfigurationAttribute(GetEgressProxyConfigurationAttributeRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetEgressProxyConfigurationAttribute").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetEgressProxyConfigurationAttributeResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetEgressProxyConfigurationAttributeResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p><em>GetEgressProxyGatewayAttribute</em>* is a synchronous operation that returns the current attributes of the egress proxy gateway in real time.
     * You can determine the current status of the egress proxy gateway based on the returned <strong>Status</strong> value. For example, <strong>Provisioning</strong> indicates that the gateway is being created, <strong>Active</strong> indicates that the gateway is running, <strong>Configuring</strong> indicates that the gateway configuration is being changed, and <strong>Inactive</strong> indicates that the gateway is stopped.</p>
     * 
     * @param request the request parameters of GetEgressProxyGatewayAttribute  GetEgressProxyGatewayAttributeRequest
     * @return GetEgressProxyGatewayAttributeResponse
     */
    @Override
    public CompletableFuture<GetEgressProxyGatewayAttributeResponse> getEgressProxyGatewayAttribute(GetEgressProxyGatewayAttributeRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetEgressProxyGatewayAttribute").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetEgressProxyGatewayAttributeResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetEgressProxyGatewayAttributeResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p><em>GetEgressProxyIpPoolAttribute</em>* is a synchronous API operation that returns the current attribute information of the egress proxy IP pool in real time after it is called.
     * You can determine the current status of the egress proxy IP pool based on the returned <strong>Status</strong> parameter. For example, <strong>Provisioning</strong> indicates that the pool is being created, <strong>Available</strong> indicates that the pool is available, and <strong>Configuring</strong> indicates that the pool is being reconfigured.</p>
     * 
     * @param request the request parameters of GetEgressProxyIpPoolAttribute  GetEgressProxyIpPoolAttributeRequest
     * @return GetEgressProxyIpPoolAttributeResponse
     */
    @Override
    public CompletableFuture<GetEgressProxyIpPoolAttributeResponse> getEgressProxyIpPoolAttribute(GetEgressProxyIpPoolAttributeRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetEgressProxyIpPoolAttribute").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetEgressProxyIpPoolAttributeResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetEgressProxyIpPoolAttributeResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p><em>GetEgressProxyRuleGroupAttribute</em>* is a synchronous operation that returns the current attributes of an egress proxy rule group in real time.
     * The list of egress rules is grouped by effective stage. Rules within the same stage are sorted in ascending order of priority.</p>
     * 
     * @param request the request parameters of GetEgressProxyRuleGroupAttribute  GetEgressProxyRuleGroupAttributeRequest
     * @return GetEgressProxyRuleGroupAttributeResponse
     */
    @Override
    public CompletableFuture<GetEgressProxyRuleGroupAttributeResponse> getEgressProxyRuleGroupAttribute(GetEgressProxyRuleGroupAttributeRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetEgressProxyRuleGroupAttribute").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetEgressProxyRuleGroupAttributeResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetEgressProxyRuleGroupAttributeResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p><em>ListEgressProxyConfigurations</em>* is a synchronous operation that returns a list of egress proxy configurations that meet the specified conditions in real time. The results are paginated by using <strong>MaxResults</strong> and <strong>NextToken</strong>:</p>
     * <ul>
     * <li>If <strong>NextToken</strong> is empty, all data has been returned.</li>
     * <li>If <strong>NextToken</strong> has a value, you can use it as the <strong>NextToken</strong> parameter in the next call to continue the query.</li>
     * </ul>
     * 
     * @param request the request parameters of ListEgressProxyConfigurations  ListEgressProxyConfigurationsRequest
     * @return ListEgressProxyConfigurationsResponse
     */
    @Override
    public CompletableFuture<ListEgressProxyConfigurationsResponse> listEgressProxyConfigurations(ListEgressProxyConfigurationsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("ListEgressProxyConfigurations").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListEgressProxyConfigurationsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListEgressProxyConfigurationsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>You can invoke this API operation to perform a paged query on egress proxy gateway instances in a specified region and return the basic information of each instance.
     * You can perform a filtered query based on conditional parameters such as the egress proxy gateway instance ID, name, VPC, status, associated egress proxy configuration, resource group, or label.
     * <strong>ListEgressProxyGateways</strong> is a synchronization operation. After you invoke the operation, it returns a list of egress proxy gateway instances that meet the specified conditions in real-time. The results support paging through <strong>MaxResults</strong> and <strong>NextToken</strong>:</p>
     * <ul>
     * <li>If <strong>NextToken</strong> is empty, all data is returned.</li>
     * <li>If <strong>NextToken</strong> has a value, you can use it as the <strong>NextToken</strong> parameter the next time you invoke the operation to continue the paged query.</li>
     * </ul>
     * 
     * @param request the request parameters of ListEgressProxyGateways  ListEgressProxyGatewaysRequest
     * @return ListEgressProxyGatewaysResponse
     */
    @Override
    public CompletableFuture<ListEgressProxyGatewaysResponse> listEgressProxyGateways(ListEgressProxyGatewaysRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("ListEgressProxyGateways").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListEgressProxyGatewaysResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListEgressProxyGatewaysResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Invokes this API operation to perform a paged query of egress proxy IP pools.
     * You can filter the query results by egress proxy gateway ID, egress proxy IP pool ID, egress proxy IP pool name, status, or tag.
     * <strong>ListEgressProxyIpPools</strong> is a synchronous API operation that returns a list of egress proxy IP pools that meet the specified conditions in real time after you invoke it. The response is paginated by using <strong>MaxResults</strong> and <strong>NextToken</strong>:</p>
     * <ul>
     * <li>If <strong>NextToken</strong> is empty, all data has been returned.</li>
     * <li>If <strong>NextToken</strong> has a value, you can use it as the <strong>NextToken</strong> parameter in the next invocation to continue the paged query.</li>
     * </ul>
     * 
     * @param request the request parameters of ListEgressProxyIpPools  ListEgressProxyIpPoolsRequest
     * @return ListEgressProxyIpPoolsResponse
     */
    @Override
    public CompletableFuture<ListEgressProxyIpPoolsResponse> listEgressProxyIpPools(ListEgressProxyIpPoolsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("ListEgressProxyIpPools").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListEgressProxyIpPoolsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListEgressProxyIpPoolsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Calls this API operation to query egress proxy rule groups in a specified region by page.
     * You can filter the query results by egress proxy rule group ID, name, status, resource group, or tag.
     * <strong>ListEgressProxyRuleGroups</strong> is a synchronous API operation that returns the list of egress proxy rule groups that meet the conditions in real time. The returned results are paginated by using <strong>MaxResults</strong> and <strong>NextToken</strong>:</p>
     * <ul>
     * <li>If <strong>NextToken</strong> is empty, all data has been returned.</li>
     * <li>If <strong>NextToken</strong> has a value, you can use it as the <strong>NextToken</strong> for the next call to continue the query.</li>
     * </ul>
     * 
     * @param request the request parameters of ListEgressProxyRuleGroups  ListEgressProxyRuleGroupsRequest
     * @return ListEgressProxyRuleGroupsResponse
     */
    @Override
    public CompletableFuture<ListEgressProxyRuleGroupsResponse> listEgressProxyRuleGroups(ListEgressProxyRuleGroupsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("ListEgressProxyRuleGroups").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListEgressProxyRuleGroupsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListEgressProxyRuleGroupsResponse> future = new CompletableFuture<>();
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
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("ListTagResources").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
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
     * <p>Moves a resource to another resource group. After the resource is moved, it belongs to the new resource group. For valid values of ResourceType, see the parameter description.</p>
     * 
     * @param request the request parameters of MoveResourceGroup  MoveResourceGroupRequest
     * @return MoveResourceGroupResponse
     */
    @Override
    public CompletableFuture<MoveResourceGroupResponse> moveResourceGroup(MoveResourceGroupRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("MoveResourceGroup").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(MoveResourceGroupResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<MoveResourceGroupResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation to remove IP addresses from an egress proxy IP address pool, take note of the following items:</p>
     * <ul>
     * <li>You can remove IP addresses only when the egress proxy IP address pool is in the <strong>Available</strong> state.</li>
     * <li>The type of the addresses to be removed must match the address type (AddressType) of the IPAM pool:<ul>
     * <li>If the IPAM pool uses private endpoints (Intranet), specify the private network IPv4 addresses to be removed by using PrivateIpv4Address.</li>
     * <li>If the IPAM pool uses public IP addresses (Internet), specify the elastic IP addresses (EIPs) to be removed by using EipAllocationId.</li>
     * </ul>
     * </li>
     * <li>The addresses to be removed must already exist in the IP address pool. You cannot specify the same address multiple times in a single request.</li>
     * <li>At least one IP address must be retained in each zone. You cannot remove all addresses in a zone.</li>
     * <li>The <strong>RemoveIpAddressesFromEgressProxyIpPool</strong> operation is asynchronous. After the operation is called, the addresses are not immediately removed, and the removal task is still running in the background. You can call <strong>GetEgressProxyIpPoolAttribute</strong> to query the status of the egress proxy IP address pool:<ul>
     * <li>If the egress proxy IP address pool is in the <strong>Configuring</strong> state, the configuration is being changed.</li>
     * <li>If the egress proxy IP address pool is in the <strong>Available</strong> state, the addresses are removed.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of RemoveIpAddressesFromEgressProxyIpPool  RemoveIpAddressesFromEgressProxyIpPoolRequest
     * @return RemoveIpAddressesFromEgressProxyIpPoolResponse
     */
    @Override
    public CompletableFuture<RemoveIpAddressesFromEgressProxyIpPoolResponse> removeIpAddressesFromEgressProxyIpPool(RemoveIpAddressesFromEgressProxyIpPoolRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("RemoveIpAddressesFromEgressProxyIpPool").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(RemoveIpAddressesFromEgressProxyIpPoolResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<RemoveIpAddressesFromEgressProxyIpPoolResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of TagResources  TagResourcesRequest
     * @return TagResourcesResponse
     */
    @Override
    public CompletableFuture<TagResourcesResponse> tagResources(TagResourcesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("TagResources").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(TagResourcesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<TagResourcesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of UntagResources  UntagResourcesRequest
     * @return UntagResourcesResponse
     */
    @Override
    public CompletableFuture<UntagResourcesResponse> untagResources(UntagResourcesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("UntagResources").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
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
     * <p>When you call this operation to update an egress proxy configuration, note the following items:</p>
     * <ul>
     * <li>The <strong>UpdateEgressProxyConfigurationAttribute</strong> operation is asynchronous. After the system returns a response, the configuration attributes are not yet updated, and the update task is still running in the background. You can call GetEgressProxyConfigurationAttribute to query the status of the egress proxy configuration:<ul>
     * <li>If the egress proxy configuration is in the <strong>Configuring</strong> state, the configuration is being updated.</li>
     * <li>If the egress proxy configuration is in the <strong>Available</strong> state, the configuration is updated.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of UpdateEgressProxyConfigurationAttribute  UpdateEgressProxyConfigurationAttributeRequest
     * @return UpdateEgressProxyConfigurationAttributeResponse
     */
    @Override
    public CompletableFuture<UpdateEgressProxyConfigurationAttributeResponse> updateEgressProxyConfigurationAttribute(UpdateEgressProxyConfigurationAttributeRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("UpdateEgressProxyConfigurationAttribute").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateEgressProxyConfigurationAttributeResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateEgressProxyConfigurationAttributeResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>The <strong>UpdateEgressProxyGatewayAttribute</strong> operation is asynchronous. After you call this operation, the system returns a request ID, but the attributes of the egress proxy gateway instance are not immediately modified. The modification task is still running in the background. You can call <strong>GetEgressProxyGatewayAttribute</strong> to query the status of the egress proxy gateway instance:</p>
     * <ul>
     * <li>If the egress proxy gateway instance is in the <strong>Configuring</strong> state, the attributes are being modified.</li>
     * <li>If the egress proxy gateway instance is in the <strong>Active</strong> state, the attributes are modified.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateEgressProxyGatewayAttribute  UpdateEgressProxyGatewayAttributeRequest
     * @return UpdateEgressProxyGatewayAttributeResponse
     */
    @Override
    public CompletableFuture<UpdateEgressProxyGatewayAttributeResponse> updateEgressProxyGatewayAttribute(UpdateEgressProxyGatewayAttributeRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("UpdateEgressProxyGatewayAttribute").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateEgressProxyGatewayAttributeResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateEgressProxyGatewayAttributeResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>The <strong>UpdateEgressProxyIpPoolAttribute</strong> operation is asynchronous. After the operation is called, the attributes of the egress proxy IP address pool are not immediately updated, and the backend update task is still in progress. You can call <strong>GetEgressProxyIpPoolAttribute</strong> to query the status of the egress proxy IP address pool:</p>
     * <ul>
     * <li>If the egress proxy IP address pool is in the <strong>Configuring</strong> state, the attributes are being updated.</li>
     * <li>If the egress proxy IP address pool is in the <strong>Available</strong> state, the attributes are updated.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateEgressProxyIpPoolAttribute  UpdateEgressProxyIpPoolAttributeRequest
     * @return UpdateEgressProxyIpPoolAttributeResponse
     */
    @Override
    public CompletableFuture<UpdateEgressProxyIpPoolAttributeResponse> updateEgressProxyIpPoolAttribute(UpdateEgressProxyIpPoolAttributeRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("UpdateEgressProxyIpPoolAttribute").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateEgressProxyIpPoolAttributeResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateEgressProxyIpPoolAttributeResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation to update the attributes of an egress rule group, take note of the following items:</p>
     * <ul>
     * <li>The <strong>UpdateEgressProxyRuleGroupAttribute</strong> operation is asynchronous. After you send the request, the system returns a request ID, but the attributes of the egress rule group are not immediately updated. The update task is still running in the background. You can call GetEgressProxyRuleGroupAttribute to query the status of the egress rule group:<ul>
     * <li>If the egress rule group is in the <strong>Configuring</strong> state, the rule group is being updated.</li>
     * <li>If the egress rule group is in the <strong>Available</strong> state, the rule group is updated.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of UpdateEgressProxyRuleGroupAttribute  UpdateEgressProxyRuleGroupAttributeRequest
     * @return UpdateEgressProxyRuleGroupAttributeResponse
     */
    @Override
    public CompletableFuture<UpdateEgressProxyRuleGroupAttributeResponse> updateEgressProxyRuleGroupAttribute(UpdateEgressProxyRuleGroupAttributeRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("UpdateEgressProxyRuleGroupAttribute").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateEgressProxyRuleGroupAttributeResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateEgressProxyRuleGroupAttributeResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation to batch update the attributes of existing egress rules in a specified egress rule group, note the following items:</p>
     * <ul>
     * <li>When you modify matching conditions, use AddConditions to add conditions and RemoveConditions to remove conditions.</li>
     * <li>When you modify the priority (Priority), the priorities of rules in the same effective stage of the same egress rule group must be unique. Valid values: 1 to 1000. A smaller value indicates a higher priority.</li>
     * <li>This operation is asynchronous. After the system returns a request ID, the modification task continues to run in the background. You can call GetEgressProxyRuleGroupAttribute to query the status of the egress rule group:<ul>
     * <li>If the egress rule group is in the <strong>Configuring</strong> state, the rules are being modified.</li>
     * <li>If the egress rule group is in the <strong>Available</strong> state, the rules are successfully modified.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of UpdateEgressProxyRulesAttribute  UpdateEgressProxyRulesAttributeRequest
     * @return UpdateEgressProxyRulesAttributeResponse
     */
    @Override
    public CompletableFuture<UpdateEgressProxyRulesAttributeResponse> updateEgressProxyRulesAttribute(UpdateEgressProxyRulesAttributeRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("UpdateEgressProxyRulesAttribute").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateEgressProxyRulesAttributeResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateEgressProxyRulesAttributeResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

}
