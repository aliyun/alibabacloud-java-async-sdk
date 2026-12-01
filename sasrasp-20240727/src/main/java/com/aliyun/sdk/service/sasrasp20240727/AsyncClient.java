// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sasrasp20240727;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.sasrasp20240727.models.*;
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
     * @param request the request parameters of DescribeAttackProtectionCount  DescribeAttackProtectionCountRequest
     * @return DescribeAttackProtectionCountResponse
     */
    CompletableFuture<DescribeAttackProtectionCountResponse> describeAttackProtectionCount(DescribeAttackProtectionCountRequest request);

    /**
     * @param request the request parameters of DescribeAttacks  DescribeAttacksRequest
     * @return DescribeAttacksResponse
     */
    CompletableFuture<DescribeAttacksResponse> describeAttacks(DescribeAttacksRequest request);

    /**
     * @param request the request parameters of DescribeSaeMsgByPodList  DescribeSaeMsgByPodListRequest
     * @return DescribeSaeMsgByPodListResponse
     */
    CompletableFuture<DescribeSaeMsgByPodListResponse> describeSaeMsgByPodList(DescribeSaeMsgByPodListRequest request);

    /**
     * @param request the request parameters of DescribeSasApplications  DescribeSasApplicationsRequest
     * @return DescribeSasApplicationsResponse
     */
    CompletableFuture<DescribeSasApplicationsResponse> describeSasApplications(DescribeSasApplicationsRequest request);

    /**
     * @param request the request parameters of DescribeSasAttachRecords  DescribeSasAttachRecordsRequest
     * @return DescribeSasAttachRecordsResponse
     */
    CompletableFuture<DescribeSasAttachRecordsResponse> describeSasAttachRecords(DescribeSasAttachRecordsRequest request);

    /**
     * @param request the request parameters of DescribeSasEcsAttachMsg  DescribeSasEcsAttachMsgRequest
     * @return DescribeSasEcsAttachMsgResponse
     */
    CompletableFuture<DescribeSasEcsAttachMsgResponse> describeSasEcsAttachMsg(DescribeSasEcsAttachMsgRequest request);

    /**
     * @param request the request parameters of DescribeSasInstances  DescribeSasInstancesRequest
     * @return DescribeSasInstancesResponse
     */
    CompletableFuture<DescribeSasInstancesResponse> describeSasInstances(DescribeSasInstancesRequest request);

}
