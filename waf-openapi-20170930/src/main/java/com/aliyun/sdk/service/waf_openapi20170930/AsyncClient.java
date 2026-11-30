// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.waf_openapi20170930;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.waf_openapi20170930.models.*;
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
     * @param request the request parameters of AppOpenAck  AppOpenAckRequest
     * @return AppOpenAckResponse
     */
    CompletableFuture<AppOpenAckResponse> appOpenAck(AppOpenAckRequest request);

    /**
     * @param request the request parameters of CreateDomainConfig  CreateDomainConfigRequest
     * @return CreateDomainConfigResponse
     */
    CompletableFuture<CreateDomainConfigResponse> createDomainConfig(CreateDomainConfigRequest request);

    /**
     * @param request the request parameters of DescribeDomainNames  DescribeDomainNamesRequest
     * @return DescribeDomainNamesResponse
     */
    CompletableFuture<DescribeDomainNamesResponse> describeDomainNames(DescribeDomainNamesRequest request);

    /**
     * @param request the request parameters of DescribeDomains  DescribeDomainsRequest
     * @return DescribeDomainsResponse
     */
    CompletableFuture<DescribeDomainsResponse> describeDomains(DescribeDomainsRequest request);

    /**
     * @param request the request parameters of DescribeHttpsCertInUse  DescribeHttpsCertInUseRequest
     * @return DescribeHttpsCertInUseResponse
     */
    CompletableFuture<DescribeHttpsCertInUseResponse> describeHttpsCertInUse(DescribeHttpsCertInUseRequest request);

    /**
     * @param request the request parameters of DescribeNeedUpgradeDomainLimit  DescribeNeedUpgradeDomainLimitRequest
     * @return DescribeNeedUpgradeDomainLimitResponse
     */
    CompletableFuture<DescribeNeedUpgradeDomainLimitResponse> describeNeedUpgradeDomainLimit(DescribeNeedUpgradeDomainLimitRequest request);

    /**
     * @param request the request parameters of DescribePackage  DescribePackageRequest
     * @return DescribePackageResponse
     */
    CompletableFuture<DescribePackageResponse> describePackage(DescribePackageRequest request);

    /**
     * @param request the request parameters of DescribeQps  DescribeQpsRequest
     * @return DescribeQpsResponse
     */
    CompletableFuture<DescribeQpsResponse> describeQps(DescribeQpsRequest request);

    /**
     * @param request the request parameters of DescribeRegionStatus  DescribeRegionStatusRequest
     * @return DescribeRegionStatusResponse
     */
    CompletableFuture<DescribeRegionStatusResponse> describeRegionStatus(DescribeRegionStatusRequest request);

    /**
     * @param request the request parameters of DescribeRegions  DescribeRegionsRequest
     * @return DescribeRegionsResponse
     */
    CompletableFuture<DescribeRegionsResponse> describeRegions(DescribeRegionsRequest request);

    /**
     * @param request the request parameters of ModifyDomainConfig  ModifyDomainConfigRequest
     * @return ModifyDomainConfigResponse
     */
    CompletableFuture<ModifyDomainConfigResponse> modifyDomainConfig(ModifyDomainConfigRequest request);

    /**
     * @param request the request parameters of ModifyDomainPackageCount  ModifyDomainPackageCountRequest
     * @return ModifyDomainPackageCountResponse
     */
    CompletableFuture<ModifyDomainPackageCountResponse> modifyDomainPackageCount(ModifyDomainPackageCountRequest request);

    /**
     * @param request the request parameters of ModifyWafSwitch  ModifyWafSwitchRequest
     * @return ModifyWafSwitchResponse
     */
    CompletableFuture<ModifyWafSwitchResponse> modifyWafSwitch(ModifyWafSwitchRequest request);

}
