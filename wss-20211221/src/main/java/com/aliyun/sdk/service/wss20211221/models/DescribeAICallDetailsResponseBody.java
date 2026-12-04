// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.wss20211221.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link DescribeAICallDetailsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeAICallDetailsResponseBody</p>
 */
public class DescribeAICallDetailsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("CallDetails")
    private java.util.List<CallDetails> callDetails;

    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("QueryEndTime")
    private String queryEndTime;

    @com.aliyun.core.annotation.NameInMap("QueryStartTime")
    private String queryStartTime;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Long totalCount;

    private DescribeAICallDetailsResponseBody(Builder builder) {
        this.callDetails = builder.callDetails;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.queryEndTime = builder.queryEndTime;
        this.queryStartTime = builder.queryStartTime;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeAICallDetailsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return callDetails
     */
    public java.util.List<CallDetails> getCallDetails() {
        return this.callDetails;
    }

    /**
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return queryEndTime
     */
    public String getQueryEndTime() {
        return this.queryEndTime;
    }

    /**
     * @return queryStartTime
     */
    public String getQueryStartTime() {
        return this.queryStartTime;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return totalCount
     */
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private java.util.List<CallDetails> callDetails; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String queryEndTime; 
        private String queryStartTime; 
        private String requestId; 
        private Long totalCount; 

        private Builder() {
        } 

        private Builder(DescribeAICallDetailsResponseBody model) {
            this.callDetails = model.callDetails;
            this.pageNumber = model.pageNumber;
            this.pageSize = model.pageSize;
            this.queryEndTime = model.queryEndTime;
            this.queryStartTime = model.queryStartTime;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The list of AI invocation details on the current page. If no records are found, an empty array is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>[]</p>
         */
        public Builder callDetails(java.util.List<CallDetails> callDetails) {
            this.callDetails = callDetails;
            return this;
        }

        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The actual end time of the query, in the ISO 8601 standard and UTC+08:00 time zone. Reuse this value when you turn pages.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-06T00:00:00+08:00</p>
         */
        public Builder queryEndTime(String queryEndTime) {
            this.queryEndTime = queryEndTime;
            return this;
        }

        /**
         * <p>The actual start time of the query, in the ISO 8601 standard and UTC+08:00 time zone. Reuse this value when you turn pages.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-05T00:00:00+08:00</p>
         */
        public Builder queryStartTime(String queryStartTime) {
            this.queryStartTime = queryStartTime;
            return this;
        }

        /**
         * <p>The request ID of the current API operation, which is used to troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>00000000-0000-4000-8000-000000000001</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of invocation records that meet the query conditions, including records that do not match any deducted points.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder totalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public DescribeAICallDetailsResponseBody build() {
            return new DescribeAICallDetailsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeAICallDetailsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeAICallDetailsResponseBody</p>
     */
    public static class PointsBreakdown extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ExplicitCacheCreation")
        private String explicitCacheCreation;

        @com.aliyun.core.annotation.NameInMap("ExplicitCacheHit")
        private String explicitCacheHit;

        @com.aliyun.core.annotation.NameInMap("ImplicitCacheHit")
        private String implicitCacheHit;

        @com.aliyun.core.annotation.NameInMap("NormalInput")
        private String normalInput;

        @com.aliyun.core.annotation.NameInMap("Output")
        private String output;

        private PointsBreakdown(Builder builder) {
            this.explicitCacheCreation = builder.explicitCacheCreation;
            this.explicitCacheHit = builder.explicitCacheHit;
            this.implicitCacheHit = builder.implicitCacheHit;
            this.normalInput = builder.normalInput;
            this.output = builder.output;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PointsBreakdown create() {
            return builder().build();
        }

        /**
         * @return explicitCacheCreation
         */
        public String getExplicitCacheCreation() {
            return this.explicitCacheCreation;
        }

        /**
         * @return explicitCacheHit
         */
        public String getExplicitCacheHit() {
            return this.explicitCacheHit;
        }

        /**
         * @return implicitCacheHit
         */
        public String getImplicitCacheHit() {
            return this.implicitCacheHit;
        }

        /**
         * @return normalInput
         */
        public String getNormalInput() {
            return this.normalInput;
        }

        /**
         * @return output
         */
        public String getOutput() {
            return this.output;
        }

        public static final class Builder {
            private String explicitCacheCreation; 
            private String explicitCacheHit; 
            private String implicitCacheHit; 
            private String normalInput; 
            private String output; 

            private Builder() {
            } 

            private Builder(PointsBreakdown model) {
                this.explicitCacheCreation = model.explicitCacheCreation;
                this.explicitCacheHit = model.explicitCacheHit;
                this.implicitCacheHit = model.implicitCacheHit;
                this.normalInput = model.normalInput;
                this.output = model.output;
            } 

            /**
             * <p>The explicit cache creation points, in points, represented as a decimal string. A true zero value is 0.</p>
             * 
             * <strong>example:</strong>
             * <p>0.15</p>
             */
            public Builder explicitCacheCreation(String explicitCacheCreation) {
                this.explicitCacheCreation = explicitCacheCreation;
                return this;
            }

            /**
             * <p>The explicit cache hit points, in points, represented as a decimal string. A true zero value is 0.</p>
             * 
             * <strong>example:</strong>
             * <p>0.01896</p>
             */
            public Builder explicitCacheHit(String explicitCacheHit) {
                this.explicitCacheHit = explicitCacheHit;
                return this;
            }

            /**
             * <p>The implicit cache hit points, in points, represented as a decimal string. A true zero value is 0.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder implicitCacheHit(String implicitCacheHit) {
                this.implicitCacheHit = implicitCacheHit;
                return this;
            }

            /**
             * <p>The normal input points, in points, represented as a decimal string. A true zero value is 0.</p>
             * 
             * <strong>example:</strong>
             * <p>0.02</p>
             */
            public Builder normalInput(String normalInput) {
                this.normalInput = normalInput;
                return this;
            }

            /**
             * <p>The output points, in points, represented as a decimal string. A true zero value is 0.</p>
             * 
             * <strong>example:</strong>
             * <p>0.1</p>
             */
            public Builder output(String output) {
                this.output = output;
                return this;
            }

            public PointsBreakdown build() {
                return new PointsBreakdown(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeAICallDetailsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeAICallDetailsResponseBody</p>
     */
    public static class CallDetails extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AgentType")
        private String agentType;

        @com.aliyun.core.annotation.NameInMap("BatchId")
        private String batchId;

        @com.aliyun.core.annotation.NameInMap("CallStatus")
        private String callStatus;

        @com.aliyun.core.annotation.NameInMap("CallTime")
        private String callTime;

        @com.aliyun.core.annotation.NameInMap("CallType")
        private String callType;

        @com.aliyun.core.annotation.NameInMap("FirstTokenLatencyMs")
        private Long firstTokenLatencyMs;

        @com.aliyun.core.annotation.NameInMap("GatewayRegion")
        private String gatewayRegion;

        @com.aliyun.core.annotation.NameInMap("HttpStatusCode")
        private Integer httpStatusCode;

        @com.aliyun.core.annotation.NameInMap("InputToken")
        private Long inputToken;

        @com.aliyun.core.annotation.NameInMap("InstanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("Model")
        private String model;

        @com.aliyun.core.annotation.NameInMap("Points")
        private String points;

        @com.aliyun.core.annotation.NameInMap("PointsBreakdown")
        private PointsBreakdown pointsBreakdown;

        @com.aliyun.core.annotation.NameInMap("RequestId")
        private String requestId;

        @com.aliyun.core.annotation.NameInMap("UpstreamRequestId")
        private String upstreamRequestId;

        @com.aliyun.core.annotation.NameInMap("WyId")
        private String wyId;

        private CallDetails(Builder builder) {
            this.agentType = builder.agentType;
            this.batchId = builder.batchId;
            this.callStatus = builder.callStatus;
            this.callTime = builder.callTime;
            this.callType = builder.callType;
            this.firstTokenLatencyMs = builder.firstTokenLatencyMs;
            this.gatewayRegion = builder.gatewayRegion;
            this.httpStatusCode = builder.httpStatusCode;
            this.inputToken = builder.inputToken;
            this.instanceId = builder.instanceId;
            this.model = builder.model;
            this.points = builder.points;
            this.pointsBreakdown = builder.pointsBreakdown;
            this.requestId = builder.requestId;
            this.upstreamRequestId = builder.upstreamRequestId;
            this.wyId = builder.wyId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CallDetails create() {
            return builder().build();
        }

        /**
         * @return agentType
         */
        public String getAgentType() {
            return this.agentType;
        }

        /**
         * @return batchId
         */
        public String getBatchId() {
            return this.batchId;
        }

        /**
         * @return callStatus
         */
        public String getCallStatus() {
            return this.callStatus;
        }

        /**
         * @return callTime
         */
        public String getCallTime() {
            return this.callTime;
        }

        /**
         * @return callType
         */
        public String getCallType() {
            return this.callType;
        }

        /**
         * @return firstTokenLatencyMs
         */
        public Long getFirstTokenLatencyMs() {
            return this.firstTokenLatencyMs;
        }

        /**
         * @return gatewayRegion
         */
        public String getGatewayRegion() {
            return this.gatewayRegion;
        }

        /**
         * @return httpStatusCode
         */
        public Integer getHttpStatusCode() {
            return this.httpStatusCode;
        }

        /**
         * @return inputToken
         */
        public Long getInputToken() {
            return this.inputToken;
        }

        /**
         * @return instanceId
         */
        public String getInstanceId() {
            return this.instanceId;
        }

        /**
         * @return model
         */
        public String getModel() {
            return this.model;
        }

        /**
         * @return points
         */
        public String getPoints() {
            return this.points;
        }

        /**
         * @return pointsBreakdown
         */
        public PointsBreakdown getPointsBreakdown() {
            return this.pointsBreakdown;
        }

        /**
         * @return requestId
         */
        public String getRequestId() {
            return this.requestId;
        }

        /**
         * @return upstreamRequestId
         */
        public String getUpstreamRequestId() {
            return this.upstreamRequestId;
        }

        /**
         * @return wyId
         */
        public String getWyId() {
            return this.wyId;
        }

        public static final class Builder {
            private String agentType; 
            private String batchId; 
            private String callStatus; 
            private String callTime; 
            private String callType; 
            private Long firstTokenLatencyMs; 
            private String gatewayRegion; 
            private Integer httpStatusCode; 
            private Long inputToken; 
            private String instanceId; 
            private String model; 
            private String points; 
            private PointsBreakdown pointsBreakdown; 
            private String requestId; 
            private String upstreamRequestId; 
            private String wyId; 

            private Builder() {
            } 

            private Builder(CallDetails model) {
                this.agentType = model.agentType;
                this.batchId = model.batchId;
                this.callStatus = model.callStatus;
                this.callTime = model.callTime;
                this.callType = model.callType;
                this.firstTokenLatencyMs = model.firstTokenLatencyMs;
                this.gatewayRegion = model.gatewayRegion;
                this.httpStatusCode = model.httpStatusCode;
                this.inputToken = model.inputToken;
                this.instanceId = model.instanceId;
                this.model = model.model;
                this.points = model.points;
                this.pointsBreakdown = model.pointsBreakdown;
                this.requestId = model.requestId;
                this.upstreamRequestId = model.upstreamRequestId;
                this.wyId = model.wyId;
            } 

            /**
             * <p>The product or agent type associated with the invocation, which retains the original value from the deduction record. If no match is found or the query fails, this parameter is not returned.</p>
             * 
             * <strong>example:</strong>
             * <p>AIComputer</p>
             */
            public Builder agentType(String agentType) {
                this.agentType = agentType;
                return this;
            }

            /**
             * <p>The ID of the batch task to which the invocation belongs. Multiple sub-requests under the same task share the same BatchId.</p>
             * 
             * <strong>example:</strong>
             * <p>batch-wy-7022562562d7497d808cf9e05c607fcd</p>
             */
            public Builder batchId(String batchId) {
                this.batchId = batchId;
                return this;
            }

            /**
             * <p>The invocation status. Valid values:</p>
             * <ul>
             * <li>SUCCESS: The invocation is successful (HTTP 2xx).</li>
             * <li>RATE_LIMITED: The invocation is throttled (429).</li>
             * <li>TIMEOUT: The invocation times out (504).</li>
             * <li>FAILED: The invocation fails due to other reasons.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>SUCCESS</p>
             */
            public Builder callStatus(String callStatus) {
                this.callStatus = callStatus;
                return this;
            }

            /**
             * <p>The time of the model invocation log, in the ISO 8601 standard and UTC+08:00 time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-05T12:30:00+08:00</p>
             */
            public Builder callTime(String callTime) {
                this.callTime = callTime;
                return this;
            }

            /**
             * <p>The source type of the invocation. This is not the success or failure status.</p>
             * 
             * <strong>example:</strong>
             * <p>REALTIME: real-time invocation;
             * BATCH: batch invocation</p>
             */
            public Builder callType(String callType) {
                this.callType = callType;
                return this;
            }

            /**
             * <p>The latency of the first token, in milliseconds. If the invocation fails or no first token data is available, this parameter is empty.</p>
             * 
             * <strong>example:</strong>
             * <p>620</p>
             */
            public Builder firstTokenLatencyMs(Long firstTokenLatencyMs) {
                this.firstTokenLatencyMs = firstTokenLatencyMs;
                return this;
            }

            /**
             * <p>The actual data region of the invocation log.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-shanghai</p>
             */
            public Builder gatewayRegion(String gatewayRegion) {
                this.gatewayRegion = gatewayRegion;
                return this;
            }

            /**
             * <p>The HTTP status code returned by the AI gateway.</p>
             * 
             * <strong>example:</strong>
             * <p>200</p>
             */
            public Builder httpStatusCode(Integer httpStatusCode) {
                this.httpStatusCode = httpStatusCode;
                return this;
            }

            /**
             * <p>The number of original input tokens. If no valid data is available, this parameter is empty.</p>
             * 
             * <strong>example:</strong>
             * <p>1200</p>
             */
            public Builder inputToken(Long inputToken) {
                this.inputToken = inputToken;
                return this;
            }

            /**
             * <p>The instance ID of the product associated with the model invocation.</p>
             * 
             * <strong>example:</strong>
             * <p>example-instance-001</p>
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * <p>The ID of the actually invoked model. If the actual model is missing, the requested model is used as a fallback.</p>
             * 
             * <strong>example:</strong>
             * <p>example-model</p>
             */
            public Builder model(String model) {
                this.model = model;
                return this;
            }

            /**
             * <p>The actual deducted points that are matched, returned as a decimal string. A true zero value is returned as 0. If no match is found or the query fails, this parameter is not returned. Do not treat a missing value as zero.</p>
             * 
             * <strong>example:</strong>
             * <p>0.28896</p>
             */
            public Builder points(String points) {
                this.points = points;
                return this;
            }

            /**
             * <p>The point composition of the matched deduction record for this invocation, which comes from the same record as Points. If valid details are missing, this object is not returned. If the object exists, all five point items are returned. The sum of the five items equals Points, and a true zero value is returned as the string 0.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;NormalInput&quot;:&quot;0.02&quot;,&quot;Output&quot;:&quot;0.1&quot;,&quot;ImplicitCacheHit&quot;:&quot;0&quot;,&quot;ExplicitCacheCreation&quot;:&quot;0.15&quot;,&quot;ExplicitCacheHit&quot;:&quot;0.01896&quot;}</p>
             */
            public Builder pointsBreakdown(PointsBreakdown pointsBreakdown) {
                this.pointsBreakdown = pointsBreakdown;
                return this;
            }

            /**
             * <p>The request ID of the AI gateway invocation. This ID is different from the request ID of the outer API operation.</p>
             * 
             * <strong>example:</strong>
             * <p>model-call-example-001</p>
             */
            public Builder requestId(String requestId) {
                this.requestId = requestId;
                return this;
            }

            /**
             * <p>The upstream request ID of a single sub-request, which corresponds to response.request_id in the batch result file. This ID is used to associate results and troubleshoot upstream issues.</p>
             * 
             * <strong>example:</strong>
             * <p>6f159282-52b7-4abf-b37b-b4ccbc96d43a</p>
             */
            public Builder upstreamRequestId(String upstreamRequestId) {
                this.upstreamRequestId = upstreamRequestId;
                return this;
            }

            /**
             * <p>The ID of the user who initiated the model invocation. If no valid data is available, this parameter is empty.</p>
             * 
             * <strong>example:</strong>
             * <p>wy-example-001</p>
             */
            public Builder wyId(String wyId) {
                this.wyId = wyId;
                return this;
            }

            public CallDetails build() {
                return new CallDetails(this);
            } 

        } 

    }
}
