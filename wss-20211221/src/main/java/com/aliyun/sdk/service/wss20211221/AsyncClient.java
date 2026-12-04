// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.wss20211221;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.wss20211221.models.*;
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
     * <p>&lt;props=&quot;china&quot;&gt;Before you call this operation, make sure that you fully understand the billing methods and <a href="https://www.aliyun.com/price/product?#/gws/detail/gws">pricing</a> of Wuying Workspace.
     * &lt;props=&quot;intl&quot;&gt;Before you call this operation, make sure that you fully understand the billing methods and <a href="https://www.alibabacloud.com/zh/product/cloud-desktop?#J_8623712560">pricing</a> of Wuying Workspace.
     * If automatic payment is not specified, this operation does not process the payment. You must use the order ID returned by this operation to construct a payment URL and complete the payment. The order takes effect and resources are provisioned only after the payment is completed.</p>
     * 
     * @param request the request parameters of CreateMultiOrder  CreateMultiOrderRequest
     * @return CreateMultiOrderResponse
     */
    CompletableFuture<CreateMultiOrderResponse> createMultiOrder(CreateMultiOrderRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation performs a paging query for AI model invocation details of a specified business edition, region, and time range under the current Alibaba Cloud account.</li>
     * <li>You can filter the results by model invocation request ID, requested model, and user ID.</li>
     * <li>Paging query results are returned in descending order of invocation time.</li>
     * <li>By default, the operation queries data from 00:00:00 of the current day in UTC+8 to the current time. The query time range cannot exceed 30 days and cannot be earlier than three calendar months before the current time.</li>
     * <li>The caller can only query data of the primary account to which the current caller identity belongs. You cannot specify other accounts.</li>
     * <li>The product of <code>PageNumber</code> and <code>PageSize</code> cannot exceed 1,000,000.</li>
     * <li>If <code>BizType</code> is not specified, the default value is Enterprise Edition.</li>
     * <li>If <code>GatewayRegion</code> is not specified, the default value is Shanghai for the China site and Singapore for the international site.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeAICallDetails  DescribeAICallDetailsRequest
     * @return DescribeAICallDetailsResponse
     */
    CompletableFuture<DescribeAICallDetailsResponse> describeAICallDetails(DescribeAICallDetailsRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li><strong>Paging support</strong>: Paging is implemented by using the <code>NextToken</code> and <code>MaxResults</code> parameters. For the first request, set <code>NextToken</code> to an empty string.</li>
     * <li><strong>Filter conditions</strong>: You can use the <code>AgentType</code> and <code>AgentIds</code> parameters to filter the returned list of agents.</li>
     * <li><strong>Status filtering</strong>: You can use the <code>Status</code> parameter to filter agents by status. Valid values: 0 (deleted) and 1 (active).</li>
     * <li><strong>Sorting</strong>: By default, the results are sorted in ascending order by <code>id</code>.</li>
     * <li><strong>Additional parameters for the anonymous version</strong>: The <code>FillInstance</code> parameter is used to automatically populate the bound JVS_COPILOT AgentId for the current logged-on user.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeCreditPackageAgents  DescribeCreditPackageAgentsRequest
     * @return DescribeCreditPackageAgentsResponse
     */
    CompletableFuture<DescribeCreditPackageAgentsResponse> describeCreditPackageAgents(DescribeCreditPackageAgentsRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This API queries credit usage details based on the dimension specified by <code>UsageType</code> (User, CreditPackage, Agent, or EndUser). The response includes the total amount, remaining amount, and used amount of the current credit package, hourly consumption samples, alert thresholds, and periodic quotas.</p>
     * <ul>
     * <li><strong>User</strong>: The user dimension. Returns the total used amount and remaining amount of all active credit packages for the current user.</li>
     * <li><strong>CreditPackage</strong>: The credit package dimension. Returns the total amount, remaining amount, and consumption samples of the specified credit package instance.</li>
     * <li><strong>Agent</strong>: The agent dimension. Returns the cumulative used amount, current period used amount, quota, and alerts for the specified agent.</li>
     * <li><strong>EndUser</strong>: The Wuying user dimension. Returns the shared credit usage, pay-as-you-go credit usage, and total credit usage for the current period of the Wuying user.
     * <strong>Note</strong>:</li>
     * <li>The <code>InstanceIds</code> parameter can be omitted when <code>UsageType=User</code>. Pass the credit package instance ID when <code>UsageType=CreditPackage</code>, the <code>AgentId</code> when <code>UsageType=Agent</code>, and the <code>WyId</code> when <code>UsageType=EndUser</code>.</li>
     * <li>Anonymous requests support the <code>FillInstance</code> parameter. If <code>InstanceIds</code> is not explicitly passed and <code>FillInstance=true</code>, the server automatically fills in the bound <code>JVS_COPILOT</code> AgentId based on the currently logged-in <code>wyId</code>.</li>
     * <li>Time window constants: The statistical window for <code>dayUsedCredit</code> is <code>now - ONE_DAY_MILLIS</code>, and the statistical window for <code>weekUsedCredit</code> is <code>now - ONE_WEEK_MILLIS</code>.</li>
     * <li>The consumption samples in <code>currentCreditConsumeList</code> are aggregated by hour and may have an asynchronous synchronization delay of up to 5 minutes.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeCreditUsageInfo  DescribeCreditUsageInfoRequest
     * @return DescribeCreditUsageInfoResponse
     */
    CompletableFuture<DescribeCreditUsageInfoResponse> describeCreditUsageInfo(DescribeCreditUsageInfoRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation supports the GET and POST methods.</li>
     * <li>The periods parameter is in JSON array format. Each element is a PeriodParam object that contains the periodUnit and baseTime fields.</li>
     * <li>The resourceTypes parameter is in JSON array format and contains multiple resource type strings.</li>
     * <li>The startTime and endTime parameters are in timestamp format and specify the time range for the query.</li>
     * <li>The pagination parameters include nextToken, maxResults, pageNo, and pageSize, which are used to control the number of returned results and pagination.</li>
     * <li>If the resourceTypes parameter contains invalid values or the JSON parsing of the periods parameter fails, a SalesClientException is thrown.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeDeductionStatistic  DescribeDeductionStatisticRequest
     * @return DescribeDeductionStatisticResponse
     */
    CompletableFuture<DescribeDeductionStatisticResponse> describeDeductionStatistic(DescribeDeductionStatisticRequest request);

    /**
     * @param request the request parameters of DescribeDeliveryAddress  DescribeDeliveryAddressRequest
     * @return DescribeDeliveryAddressResponse
     */
    CompletableFuture<DescribeDeliveryAddressResponse> describeDeliveryAddress(DescribeDeliveryAddressRequest request);

    /**
     * <b>description</b> :
     * <p>&lt;props=&quot;china&quot;&gt;Before you call this operation, make sure that you fully understand the billing methods and <a href="https://www.aliyun.com/price/product?#/gws/detail/gws">pricing</a> of Wuying.</p>
     * 
     * @param request the request parameters of DescribeGroups  DescribeGroupsRequest
     * @return DescribeGroupsResponse
     */
    CompletableFuture<DescribeGroupsResponse> describeGroups(DescribeGroupsRequest request);

    /**
     * <b>description</b> :
     * <p>Filters instances by resource type, instance, and region, and performs a paging query for the auto-renewal status.</p>
     * 
     * @param request the request parameters of DescribeInstanceAutoRenewalAttribute  DescribeInstanceAutoRenewalAttributeRequest
     * @return DescribeInstanceAutoRenewalAttributeResponse
     */
    CompletableFuture<DescribeInstanceAutoRenewalAttributeResponse> describeInstanceAutoRenewalAttribute(DescribeInstanceAutoRenewalAttributeRequest request);

    /**
     * <b>description</b> :
     * <p>Queries sold instances and their quotas and property by page based on the resource type, instance ID, business resource ID, and status.</p>
     * 
     * @param request the request parameters of DescribeInstances  DescribeInstancesRequest
     * @return DescribeInstancesResponse
     */
    CompletableFuture<DescribeInstancesResponse> describeInstances(DescribeInstancesRequest request);

    /**
     * <b>description</b> :
     * <p>&lt;props=&quot;china&quot;&gt;Before you call this operation, make sure that you fully understand the billing methods and <a href="https://www.aliyun.com/price/product?#/gws/detail/gws">pricing</a> of Wuying Workspace.</p>
     * 
     * @param request the request parameters of DescribeMultiPrice  DescribeMultiPriceRequest
     * @return DescribeMultiPriceResponse
     */
    CompletableFuture<DescribeMultiPriceResponse> describeMultiPrice(DescribeMultiPriceRequest request);

    /**
     * @param request the request parameters of DescribePackageDeductions  DescribePackageDeductionsRequest
     * @return DescribePackageDeductionsResponse
     */
    CompletableFuture<DescribePackageDeductionsResponse> describePackageDeductions(DescribePackageDeductionsRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation supports the GET and POST methods.</li>
     * <li>The <code>periods</code> parameter is in JSON array format. Each element is a <code>PeriodParam</code> object that contains the <code>periodUnit</code> and <code>baseTime</code> fields.</li>
     * <li>The <code>resourceTypes</code> parameter is in JSON array format and contains multiple resource type strings.</li>
     * <li>The <code>startTime</code> and <code>endTime</code> parameters are in timestamp format and specify the time range for the query.</li>
     * <li>The pagination parameters include <code>nextToken</code>, <code>maxResults</code>, <code>pageNo</code>, and <code>pageSize</code>, which are used to control the number of returned results and pagination.</li>
     * <li>If the <code>resourceTypes</code> parameter contains invalid values or the JSON parsing of the <code>periods</code> parameter fails, a <code>SalesClientException</code> is thrown.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeRunIdDeductions  DescribeRunIdDeductionsRequest
     * @return DescribeRunIdDeductionsResponse
     */
    CompletableFuture<DescribeRunIdDeductionsResponse> describeRunIdDeductions(DescribeRunIdDeductionsRequest request);

    /**
     * @param request the request parameters of ModifyInstanceProperties  ModifyInstancePropertiesRequest
     * @return ModifyInstancePropertiesResponse
     */
    CompletableFuture<ModifyInstancePropertiesResponse> modifyInstanceProperties(ModifyInstancePropertiesRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>You can use this API to set the credit quota for agents of a specific type. Batch configuration for multiple agents is supported.</p>
     * <h3>Precautions</h3>
     * <ul>
     * <li>The AgentType parameter specifies the type of agent for which you want to set the quota, such as JVSClaw or OpenClaw.</li>
     * <li>The AgentIds parameter is an array that can contain up to 100 agent IDs.</li>
     * <li>The CreditQuota parameter specifies the credit quota for each agent.</li>
     * </ul>
     * <h3>Examples</h3>
     * 
     * @param request the request parameters of SetAgentCreditQuota  SetAgentCreditQuotaRequest
     * @return SetAgentCreditQuotaResponse
     */
    CompletableFuture<SetAgentCreditQuotaResponse> setAgentCreditQuota(SetAgentCreditQuotaRequest request);

}
