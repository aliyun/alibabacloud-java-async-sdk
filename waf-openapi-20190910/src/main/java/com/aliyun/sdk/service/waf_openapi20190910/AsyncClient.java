// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.waf_openapi20190910;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.waf_openapi20190910.models.*;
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
     * <p>Updates the uploaded certificate and private key for a specified domain name.</p>
     * 
     * @param request the request parameters of CreateCertificate  CreateCertificateRequest
     * @return CreateCertificateResponse
     */
    CompletableFuture<CreateCertificateResponse> createCertificate(CreateCertificateRequest request);

    /**
     * <b>description</b> :
     * <p>This operation adds an SSL certificate to a specified domain name by using the certificate ID. Before you call this operation, you can call <a href="https://help.aliyun.com/document_detail/160783.html">DescribeCertificates</a> to query the IDs of all SSL certificates associated with the domain name. To ensure system stability, the queries per second (QPS) limit per user is 10. If this limit is exceeded, API calls are throttled, which may affect your services. Plan your API calls accordingly.</p>
     * 
     * @param request the request parameters of CreateCertificateByCertificateId  CreateCertificateByCertificateIdRequest
     * @return CreateCertificateByCertificateIdResponse
     */
    CompletableFuture<CreateCertificateByCertificateIdResponse> createCertificateByCertificateId(CreateCertificateByCertificateIdRequest request);

    /**
     * @param request the request parameters of CreateDomain  CreateDomainRequest
     * @return CreateDomainResponse
     */
    CompletableFuture<CreateDomainResponse> createDomain(CreateDomainRequest request);

    /**
     * <b>description</b> :
     * <p>This operation creates a rule configuration in a specified WAF protection module, such as web intrusion prevention, data security, advanced protection, bot management, access control, or rate limiting. You can specify the protection module by setting the <strong>DefenseType</strong> parameter. For more information about the valid values, see the description of the <strong>DefenseType</strong> request parameter.
     * Note: To ensure system stability, the queries per second (QPS) limit for a single user is 10. If the limit is exceeded, API calls are throttled, which may affect your business. Call this operation as needed.</p>
     * 
     * @param request the request parameters of CreateProtectionModuleRule  CreateProtectionModuleRuleRequest
     * @return CreateProtectionModuleRuleResponse
     */
    CompletableFuture<CreateProtectionModuleRuleResponse> createProtectionModuleRule(CreateProtectionModuleRuleRequest request);

    /**
     * @param request the request parameters of DeleteDomain  DeleteDomainRequest
     * @return DeleteDomainResponse
     */
    CompletableFuture<DeleteDomainResponse> deleteDomain(DeleteDomainRequest request);

    /**
     * <b>description</b> :
     * <p>After an instance is released, all data related to the instance is permanently lost and unrecoverable. Proceed with caution.</p>
     * 
     * @param request the request parameters of DeleteInstance  DeleteInstanceRequest
     * @return DeleteInstanceResponse
     */
    CompletableFuture<DeleteInstanceResponse> deleteInstance(DeleteInstanceRequest request);

    /**
     * <b>description</b> :
     * <p>This operation deletes a rule configured in a specified protection module. To ensure system stability, the queries per second (QPS) limit per user is 10. If you exceed this limit, API calls are throttled, which may affect your services. Call this API at a reasonable frequency.</p>
     * 
     * @param request the request parameters of DeleteProtectionModuleRule  DeleteProtectionModuleRuleRequest
     * @return DeleteProtectionModuleRuleResponse
     */
    CompletableFuture<DeleteProtectionModuleRuleResponse> deleteProtectionModuleRule(DeleteProtectionModuleRuleRequest request);

    /**
     * @param request the request parameters of DescribeCertMatchStatus  DescribeCertMatchStatusRequest
     * @return DescribeCertMatchStatusResponse
     */
    CompletableFuture<DescribeCertMatchStatusResponse> describeCertMatchStatus(DescribeCertMatchStatusRequest request);

    /**
     * <b>description</b> :
     * <p>This operation queries the SSL certificates associated with a domain name. These certificates are purchased through Alibaba Cloud SSL Certificates Service or uploaded to the service for hosting. The query returns information such as the certificate ID, name, associated domain names, and Subject Alternative Name (SAN) extension attributes. To ensure system stability, the queries per second (QPS) limit per user is 10. If this limit is exceeded, API calls are throttled, which may affect your services. Call this operation at a reasonable frequency.</p>
     * 
     * @param request the request parameters of DescribeCertificates  DescribeCertificatesRequest
     * @return DescribeCertificatesResponse
     */
    CompletableFuture<DescribeCertificatesResponse> describeCertificates(DescribeCertificatesRequest request);

    /**
     * @param request the request parameters of DescribeDomain  DescribeDomainRequest
     * @return DescribeDomainResponse
     */
    CompletableFuture<DescribeDomainResponse> describeDomain(DescribeDomainRequest request);

    /**
     * <b>description</b> :
     * <p>This operation queries the detailed configurations of domain names added to WAF for protection, such as the CNAME address, origin server addresses, and HTTP and HTTPS port lists. To ensure system stability, the queries per second (QPS) limit per user is 50. If this limit is exceeded, API calls are throttled, which may affect your services. Make API calls at a reasonable frequency.</p>
     * 
     * @param request the request parameters of DescribeDomainAdvanceConfigs  DescribeDomainAdvanceConfigsRequest
     * @return DescribeDomainAdvanceConfigsResponse
     */
    CompletableFuture<DescribeDomainAdvanceConfigsResponse> describeDomainAdvanceConfigs(DescribeDomainAdvanceConfigsRequest request);

    /**
     * <b>description</b> :
     * <p>This operation performs a paging query on the basic configurations (hereinafter referred to as domain configurations) of website domains that are added to WAF for protection. The configurations include the status of domain configurations and the status and mode of default protection modules, such as the rule protection engine, HTTP flood protection, and custom mitigation policy. To ensure system stability, the queries per second (QPS) limit for a single user is 50. If you call the API beyond the limit, the requests will be throttled, which may affect your business. Call this operation at a reasonable frequency.</p>
     * 
     * @param request the request parameters of DescribeDomainBasicConfigs  DescribeDomainBasicConfigsRequest
     * @return DescribeDomainBasicConfigsResponse
     */
    CompletableFuture<DescribeDomainBasicConfigsResponse> describeDomainBasicConfigs(DescribeDomainBasicConfigsRequest request);

    /**
     * <b>description</b> :
     * <p>This operation can also be used to query all domain names added to WAF protection, but it does not support paged query (that is, it can only return all domain names at once without paging). For scenarios with a large number of domain names, invoke this operation to perform a paged query (which displays results by paging and supports conditional query).</p>
     * 
     * @param request the request parameters of DescribeDomainList  DescribeDomainListRequest
     * @return DescribeDomainListResponse
     */
    CompletableFuture<DescribeDomainListResponse> describeDomainList(DescribeDomainListRequest request);

    /**
     * @param request the request parameters of DescribeDomainNames  DescribeDomainNamesRequest
     * @return DescribeDomainNamesResponse
     */
    CompletableFuture<DescribeDomainNamesResponse> describeDomainNames(DescribeDomainNamesRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the ID of the protection rule group bound to a specified domain name and the status of the intelligent rule hosting feature in the rule protection engine.
     * Note that to ensure system stability, the queries per second (QPS) limit for a single user is 10. If the limit is exceeded, API calls are throttled, which may affect your business. Call this operation as needed.</p>
     * 
     * @param request the request parameters of DescribeDomainRuleGroup  DescribeDomainRuleGroupRequest
     * @return DescribeDomainRuleGroupResponse
     */
    CompletableFuture<DescribeDomainRuleGroupResponse> describeDomainRuleGroup(DescribeDomainRuleGroupRequest request);

    /**
     * <b>description</b> :
     * <p>This operation queries the details of the WAF instance within the current Alibaba Cloud account, such as the instance ID, edition, status, and expiration time. To ensure system stability, the queries per second (QPS) limit for a single user is 50. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable frequency.</p>
     * 
     * @param request the request parameters of DescribeInstanceInfo  DescribeInstanceInfoRequest
     * @return DescribeInstanceInfoResponse
     */
    CompletableFuture<DescribeInstanceInfoResponse> describeInstanceInfo(DescribeInstanceInfoRequest request);

    /**
     * @param request the request parameters of DescribeInstanceSpecInfo  DescribeInstanceSpecInfoRequest
     * @return DescribeInstanceSpecInfoResponse
     */
    CompletableFuture<DescribeInstanceSpecInfoResponse> describeInstanceSpecInfo(DescribeInstanceSpecInfoRequest request);

    /**
     * @param request the request parameters of DescribeLogServiceStatus  DescribeLogServiceStatusRequest
     * @return DescribeLogServiceStatusResponse
     */
    CompletableFuture<DescribeLogServiceStatusResponse> describeLogServiceStatus(DescribeLogServiceStatusRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the region codes supported by the region-level IP blacklist of Web Application Firewall (WAF). To ensure system stability, the queries per second (QPS) limit per user is 100. If this limit is exceeded, API calls are throttled, which may affect your services. Call this API at a reasonable frequency.</p>
     * 
     * @param request the request parameters of DescribeProtectionModuleCodeConfig  DescribeProtectionModuleCodeConfigRequest
     * @return DescribeProtectionModuleCodeConfigResponse
     */
    CompletableFuture<DescribeProtectionModuleCodeConfigResponse> describeProtectionModuleCodeConfig(DescribeProtectionModuleCodeConfigRequest request);

    /**
     * <b>description</b> :
     * <p>This operation queries the current protection pattern used by a specified protection module in the website protection settings. Protection modules include the rule protection engine, deep learning engine, HTTP flood protection, data risk control, and proactive defense.
     * You can set the <strong>DefenseType</strong> parameter to specify the protection module to query. For more information about the valid values of this parameter, see the description of the <strong>DefenseType</strong> request parameter.
     * Before you call this operation, you must call the <a href="https://help.aliyun.com/document_detail/160780.html">CreateDomain</a> operation to create a website configuration and add the domain name of your website to WAF for protection.
     * To ensure system stability, the queries per second (QPS) limit for a single user is 10. If the limit is exceeded, the system throttles your requests, which may affect your business. Call the API at a reasonable frequency.</p>
     * 
     * @param request the request parameters of DescribeProtectionModuleMode  DescribeProtectionModuleModeRequest
     * @return DescribeProtectionModuleModeResponse
     */
    CompletableFuture<DescribeProtectionModuleModeResponse> describeProtectionModuleMode(DescribeProtectionModuleModeRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the configuration records of rules for a specified WAF protection feature module through a paged query. The modules include web intrusion prevention, data security, bot management, access control or throttling, and website whitelists.
     * You can specify the protection feature module settings by using the <strong>DefenseType</strong> parameter. For more information about the valid values of this parameter, see the description of the <strong>DefenseType</strong> request parameter.
     * To ensure system stability, the queries per second (QPS) limit for a single user is 50. If the limit is exceeded, API invocations are throttled, which may affect your business. Invoke this operation properly.</p>
     * 
     * @param request the request parameters of DescribeProtectionModuleRules  DescribeProtectionModuleRulesRequest
     * @return DescribeProtectionModuleRulesResponse
     */
    CompletableFuture<DescribeProtectionModuleRulesResponse> describeProtectionModuleRules(DescribeProtectionModuleRulesRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the enabling status of a specified WAF protection feature module. You can set the <strong>DefenseType</strong> parameter to specify the protection feature module to query. For the meaning of specific parameter values, refer to the description of the <strong>DefenseType</strong> request parameter. To ensure system stability, the queries per second (QPS) limit for a single user is 50. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable frequency.</p>
     * 
     * @param request the request parameters of DescribeProtectionModuleStatus  DescribeProtectionModuleStatusRequest
     * @return DescribeProtectionModuleStatusResponse
     */
    CompletableFuture<DescribeProtectionModuleStatusResponse> describeProtectionModuleStatus(DescribeProtectionModuleStatusRequest request);

    /**
     * @param request the request parameters of DescribeRuleGroups  DescribeRuleGroupsRequest
     * @return DescribeRuleGroupsResponse
     */
    CompletableFuture<DescribeRuleGroupsResponse> describeRuleGroups(DescribeRuleGroupsRequest request);

    /**
     * @param request the request parameters of DescribeRules  DescribeRulesRequest
     * @return DescribeRulesResponse
     */
    CompletableFuture<DescribeRulesResponse> describeRules(DescribeRulesRequest request);

    /**
     * @param request the request parameters of DescribeWafSourceIpSegment  DescribeWafSourceIpSegmentRequest
     * @return DescribeWafSourceIpSegmentResponse
     */
    CompletableFuture<DescribeWafSourceIpSegmentResponse> describeWafSourceIpSegment(DescribeWafSourceIpSegmentRequest request);

    /**
     * @param request the request parameters of ModifyDomain  ModifyDomainRequest
     * @return ModifyDomainResponse
     */
    CompletableFuture<ModifyDomainResponse> modifyDomain(ModifyDomainRequest request);

    /**
     * @param request the request parameters of ModifyDomainIpv6Status  ModifyDomainIpv6StatusRequest
     * @return ModifyDomainIpv6StatusResponse
     */
    CompletableFuture<ModifyDomainIpv6StatusResponse> modifyDomainIpv6Status(ModifyDomainIpv6StatusRequest request);

    /**
     * <b>description</b> :
     * <p>The log search feature has been upgraded to the Simple Log Service for WAF feature. For more information, see <a href="https://help.aliyun.com/document_detail/100503.html">Simple Log Service for WAF</a>. This operation is applicable only to existing users who have the log search feature. To enable or disable Simple Log Service for WAF for a domain name, call the <a href="https://help.aliyun.com/document_detail/162742.html">ModifyLogServiceStatus</a> operation.</p>
     * 
     * @param request the request parameters of ModifyLogRetrievalStatus  ModifyLogRetrievalStatusRequest
     * @return ModifyLogRetrievalStatusResponse
     */
    CompletableFuture<ModifyLogRetrievalStatusResponse> modifyLogRetrievalStatus(ModifyLogRetrievalStatusRequest request);

    /**
     * <b>description</b> :
     * <p>Before you enable the log collection feature for a domain name, make sure that the real-time log query and analysis feature is enabled for the WAF instance and that WAF is authorized to deliver recorded logs to your dedicated Logstore in Simple Log Service.
     * For more information, see <a href="https://help.aliyun.com/document_detail/100503.html">Real-time log query and analysis</a>.</p>
     * 
     * @param request the request parameters of ModifyLogServiceStatus  ModifyLogServiceStatusRequest
     * @return ModifyLogServiceStatusResponse
     */
    CompletableFuture<ModifyLogServiceStatusResponse> modifyLogServiceStatus(ModifyLogServiceStatusRequest request);

    /**
     * <b>description</b> :
     * <p>You can specify the protection module by setting the <strong>DefenseType</strong> parameter. For more information about the valid values, see the description of the <strong>DefenseType</strong> request parameter.</p>
     * 
     * @param request the request parameters of ModifyProtectionModuleMode  ModifyProtectionModuleModeRequest
     * @return ModifyProtectionModuleModeResponse
     */
    CompletableFuture<ModifyProtectionModuleModeResponse> modifyProtectionModuleMode(ModifyProtectionModuleModeRequest request);

    /**
     * <b>description</b> :
     * <p>This operation modifies the rule configurations of a specified WAF protection module, including web intrusion prevention, data security, advanced protection, bot management, access control or throttling, and whitelist modules. You can specify the protection module by setting the <strong>DefenseType</strong> parameter. For more information about the valid values, see the description of the <strong>DefenseType</strong> request parameter.
     * To ensure system stability, the queries per second (QPS) is limited to 10 per user. If the limit is exceeded, API calls are throttled, which may affect your business. Call this operation appropriately.</p>
     * 
     * @param request the request parameters of ModifyProtectionModuleRule  ModifyProtectionModuleRuleRequest
     * @return ModifyProtectionModuleRuleResponse
     */
    CompletableFuture<ModifyProtectionModuleRuleResponse> modifyProtectionModuleRule(ModifyProtectionModuleRuleRequest request);

    /**
     * <b>description</b> :
     * <p>This operation enables or disables a specified WAF protection feature module.
     * You can specify the protection feature module to configure by setting the <strong>DefenseType</strong> parameter. For more information about the valid values, see the description of the <strong>DefenseType</strong> request parameter.
     * To ensure system stability, the queries per second (QPS) limit for a single user is 20. If the limit is exceeded, API calls are throttled, which may affect your services. Call the API at a reasonable frequency.</p>
     * 
     * @param request the request parameters of ModifyProtectionModuleStatus  ModifyProtectionModuleStatusRequest
     * @return ModifyProtectionModuleStatusResponse
     */
    CompletableFuture<ModifyProtectionModuleStatusResponse> modifyProtectionModuleStatus(ModifyProtectionModuleStatusRequest request);

    /**
     * @param request the request parameters of ModifyProtectionRuleCacheStatus  ModifyProtectionRuleCacheStatusRequest
     * @return ModifyProtectionRuleCacheStatusResponse
     */
    CompletableFuture<ModifyProtectionRuleCacheStatusResponse> modifyProtectionRuleCacheStatus(ModifyProtectionRuleCacheStatusRequest request);

    /**
     * <b>description</b> :
     * <p>You can specify the protection module by setting the <strong>DefenseType</strong> parameter. For more information about the valid values, see the description of the <strong>DefenseType</strong> request parameter.</p>
     * 
     * @param request the request parameters of ModifyProtectionRuleStatus  ModifyProtectionRuleStatusRequest
     * @return ModifyProtectionRuleStatusResponse
     */
    CompletableFuture<ModifyProtectionRuleStatusResponse> modifyProtectionRuleStatus(ModifyProtectionRuleStatusRequest request);

    /**
     * <b>description</b> :
     * <p>A WAF resource represents a domain name that is added to WAF for protection. A resource group is a mechanism for organizing and managing resources within an Alibaba Cloud account. Resource groups help you manage resources across multiple projects or applications and simplify user authorization management within a single account. Domain name resources added to WAF belong to the default resource group by default. You can move WAF domain name resources to a custom resource group for grouped resource management.
     * You can create a resource group in the Alibaba Cloud Management Console. For related operations, see <a href="https://www.alibabacloud.com/help/en/resource-management/user-guide/create-a-resource-group">Create a resource group</a>. You can also create a resource group by invoking the Resource Management API. For more information, see <a href="https://www.alibabacloud.com/help/en/resource-management/api-createresourcegroup">CreateResourceGroup</a>.
     * For more information about resource groups, see <a href="https://www.alibabacloud.com/help/en/resource-management/product-overview/what-is-resource-management">What is Resource Management?</a>.</p>
     * 
     * @param request the request parameters of MoveResourceGroup  MoveResourceGroupRequest
     * @return MoveResourceGroupResponse
     */
    CompletableFuture<MoveResourceGroupResponse> moveResourceGroup(MoveResourceGroupRequest request);

    /**
     * <b>description</b> :
     * <p>This operation configures the protection rule group Settings of the rule protection DPI engine and the enablement status of the intelligent rule hosting feature for specified domain names.
     * When configuring the Settings for the protection rule group, you can use the built-in Normal, Strict, and Loose protection rule groups of WAF, or select a custom rule group. To ensure system stability, the queries per second (QPS) limit for a single user is 10. If the limit is exceeded when you invoke the API, throttling is triggered, which may affect your services. Invoke this operation properly.</p>
     * <blockquote>
     * <p>Notice:  You cannot create custom rule groups by invoking API operations. You must first create a rule group and obtain the corresponding rule group ID on the <strong>Protection Rule Group</strong> page under <strong>system administration</strong> in the <a href="https://yundun.console.aliyun.com/?p=wafnext">Web Application Firewall console</a>. Then, you can invoke this operation to apply the custom rule group to the domain name.</p>
     * </blockquote>
     * 
     * @param request the request parameters of SetDomainRuleGroup  SetDomainRuleGroupRequest
     * @return SetDomainRuleGroupResponse
     */
    CompletableFuture<SetDomainRuleGroupResponse> setDomainRuleGroup(SetDomainRuleGroupRequest request);

}
