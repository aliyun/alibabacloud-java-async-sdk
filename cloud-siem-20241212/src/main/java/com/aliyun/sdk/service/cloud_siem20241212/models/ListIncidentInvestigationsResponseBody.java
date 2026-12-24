// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cloud_siem20241212.models;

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
 * {@link ListIncidentInvestigationsResponseBody} extends {@link TeaModel}
 *
 * <p>ListIncidentInvestigationsResponseBody</p>
 */
public class ListIncidentInvestigationsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("IncidentInvestigations")
    private java.util.List<IncidentInvestigations> incidentInvestigations;

    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ListIncidentInvestigationsResponseBody(Builder builder) {
        this.incidentInvestigations = builder.incidentInvestigations;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListIncidentInvestigationsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return incidentInvestigations
     */
    public java.util.List<IncidentInvestigations> getIncidentInvestigations() {
        return this.incidentInvestigations;
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<IncidentInvestigations> incidentInvestigations; 
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListIncidentInvestigationsResponseBody model) {
            this.incidentInvestigations = model.incidentInvestigations;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of AI investigation records for the current incident.</p>
         */
        public Builder incidentInvestigations(java.util.List<IncidentInvestigations> incidentInvestigations) {
            this.incidentInvestigations = incidentInvestigations;
            return this;
        }

        /**
         * <p>The reserved field for the number of entries per page. The current operation does not paginate based on this field, and the returned value may be empty.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The reserved token for the next page. The current operation does not support pagination based on this token, and the returned value may be empty.</p>
         * 
         * <strong>example:</strong>
         * <p>AAAAASLVeIxed4466E0LVmGkzwS6hJKd9DGVGMDRM6Lu****</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The unique identifier of the request. You can use this ID to troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>4A15D31E-B38B-5F7F-8DC0-1C74408875AA</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListIncidentInvestigationsResponseBody build() {
            return new ListIncidentInvestigationsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListIncidentInvestigationsResponseBody} extends {@link TeaModel}
     *
     * <p>ListIncidentInvestigationsResponseBody</p>
     */
    public static class IncidentInvestigations extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("IncidentInvestigationAlertName")
        private String incidentInvestigationAlertName;

        @com.aliyun.core.annotation.NameInMap("IncidentInvestigationConclusion")
        private String incidentInvestigationConclusion;

        @com.aliyun.core.annotation.NameInMap("IncidentInvestigationDisplayId")
        private String incidentInvestigationDisplayId;

        @com.aliyun.core.annotation.NameInMap("IncidentInvestigationEndTime")
        private Long incidentInvestigationEndTime;

        @com.aliyun.core.annotation.NameInMap("IncidentInvestigationId")
        private String incidentInvestigationId;

        @com.aliyun.core.annotation.NameInMap("IncidentInvestigationStartTime")
        private Long incidentInvestigationStartTime;

        @com.aliyun.core.annotation.NameInMap("IncidentInvestigationStatus")
        private String incidentInvestigationStatus;

        @com.aliyun.core.annotation.NameInMap("IncidentInvestigationSummary")
        private String incidentInvestigationSummary;

        @com.aliyun.core.annotation.NameInMap("IncidentUuid")
        private String incidentUuid;

        private IncidentInvestigations(Builder builder) {
            this.incidentInvestigationAlertName = builder.incidentInvestigationAlertName;
            this.incidentInvestigationConclusion = builder.incidentInvestigationConclusion;
            this.incidentInvestigationDisplayId = builder.incidentInvestigationDisplayId;
            this.incidentInvestigationEndTime = builder.incidentInvestigationEndTime;
            this.incidentInvestigationId = builder.incidentInvestigationId;
            this.incidentInvestigationStartTime = builder.incidentInvestigationStartTime;
            this.incidentInvestigationStatus = builder.incidentInvestigationStatus;
            this.incidentInvestigationSummary = builder.incidentInvestigationSummary;
            this.incidentUuid = builder.incidentUuid;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static IncidentInvestigations create() {
            return builder().build();
        }

        /**
         * @return incidentInvestigationAlertName
         */
        public String getIncidentInvestigationAlertName() {
            return this.incidentInvestigationAlertName;
        }

        /**
         * @return incidentInvestigationConclusion
         */
        public String getIncidentInvestigationConclusion() {
            return this.incidentInvestigationConclusion;
        }

        /**
         * @return incidentInvestigationDisplayId
         */
        public String getIncidentInvestigationDisplayId() {
            return this.incidentInvestigationDisplayId;
        }

        /**
         * @return incidentInvestigationEndTime
         */
        public Long getIncidentInvestigationEndTime() {
            return this.incidentInvestigationEndTime;
        }

        /**
         * @return incidentInvestigationId
         */
        public String getIncidentInvestigationId() {
            return this.incidentInvestigationId;
        }

        /**
         * @return incidentInvestigationStartTime
         */
        public Long getIncidentInvestigationStartTime() {
            return this.incidentInvestigationStartTime;
        }

        /**
         * @return incidentInvestigationStatus
         */
        public String getIncidentInvestigationStatus() {
            return this.incidentInvestigationStatus;
        }

        /**
         * @return incidentInvestigationSummary
         */
        public String getIncidentInvestigationSummary() {
            return this.incidentInvestigationSummary;
        }

        /**
         * @return incidentUuid
         */
        public String getIncidentUuid() {
            return this.incidentUuid;
        }

        public static final class Builder {
            private String incidentInvestigationAlertName; 
            private String incidentInvestigationConclusion; 
            private String incidentInvestigationDisplayId; 
            private Long incidentInvestigationEndTime; 
            private String incidentInvestigationId; 
            private Long incidentInvestigationStartTime; 
            private String incidentInvestigationStatus; 
            private String incidentInvestigationSummary; 
            private String incidentUuid; 

            private Builder() {
            } 

            private Builder(IncidentInvestigations model) {
                this.incidentInvestigationAlertName = model.incidentInvestigationAlertName;
                this.incidentInvestigationConclusion = model.incidentInvestigationConclusion;
                this.incidentInvestigationDisplayId = model.incidentInvestigationDisplayId;
                this.incidentInvestigationEndTime = model.incidentInvestigationEndTime;
                this.incidentInvestigationId = model.incidentInvestigationId;
                this.incidentInvestigationStartTime = model.incidentInvestigationStartTime;
                this.incidentInvestigationStatus = model.incidentInvestigationStatus;
                this.incidentInvestigationSummary = model.incidentInvestigationSummary;
                this.incidentUuid = model.incidentUuid;
            } 

            /**
             * <p>The name of the alert that triggered the current AI investigation.</p>
             * 
             * <strong>example:</strong>
             * <p>Webshell alert</p>
             */
            public Builder incidentInvestigationAlertName(String incidentInvestigationAlertName) {
                this.incidentInvestigationAlertName = incidentInvestigationAlertName;
                return this;
            }

            /**
             * <p>The evaluation conclusion provided by AI based on the investigation results.</p>
             * 
             * <strong>example:</strong>
             * <p>The existing evidence is insufficient to confirm whether the attack chain is complete. Supplement the associated logs for further analysis</p>
             */
            public Builder incidentInvestigationConclusion(String incidentInvestigationConclusion) {
                this.incidentInvestigationConclusion = incidentInvestigationConclusion;
                return this;
            }

            /**
             * <p>The display ID of the investigation report. You can pass this value as IncidentInvestigationDisplayId to the GetIncidentInvestigation operation to query the report details.</p>
             * 
             * <strong>example:</strong>
             * <p>755616bb5d63046c1e4f62ea872a****</p>
             */
            public Builder incidentInvestigationDisplayId(String incidentInvestigationDisplayId) {
                this.incidentInvestigationDisplayId = incidentInvestigationDisplayId;
                return this;
            }

            /**
             * <p>The end time of the AI investigation. The value is a UNIX timestamp in seconds. If the execution end time is not recorded, the last update time of the investigation record is used. If neither is available, the value is empty.</p>
             * 
             * <strong>example:</strong>
             * <p>1786195753</p>
             */
            public Builder incidentInvestigationEndTime(Long incidentInvestigationEndTime) {
                this.incidentInvestigationEndTime = incidentInvestigationEndTime;
                return this;
            }

            /**
             * <p>The unique identifier of the investigation report. You can pass this value as IncidentInvestigationId to the GetIncidentInvestigation operation to query the report details.</p>
             * 
             * <strong>example:</strong>
             * <p>951a6a0b-14c7-4332-ace6-bff21c******</p>
             */
            public Builder incidentInvestigationId(String incidentInvestigationId) {
                this.incidentInvestigationId = incidentInvestigationId;
                return this;
            }

            /**
             * <p>The start time of the AI investigation. The value is a UNIX timestamp in seconds. If the execution start time is not recorded, the creation time of the investigation record is used. If neither is available, the value is empty.</p>
             * 
             * <strong>example:</strong>
             * <p>1786195533</p>
             */
            public Builder incidentInvestigationStartTime(Long incidentInvestigationStartTime) {
                this.incidentInvestigationStartTime = incidentInvestigationStartTime;
                return this;
            }

            /**
             * <p>The evaluation category of the investigation report. Valid values: real_attack: real attack. blocked: blocked risk. false_positive: suspected false positive. insufficient_information_to_evaluate: insufficient information to evaluate.</p>
             * 
             * <strong>example:</strong>
             * <p>insufficient_information_to_evaluate</p>
             */
            public Builder incidentInvestigationStatus(String incidentInvestigationStatus) {
                this.incidentInvestigationStatus = incidentInvestigationStatus;
                return this;
            }

            /**
             * <p>The summary of the investigation report, which outlines the incident clues and analysis results.</p>
             * 
             * <strong>example:</strong>
             * <p>A suspicious file was detected, and the existing evidence is insufficient to confirm whether the attack was successful</p>
             */
            public Builder incidentInvestigationSummary(String incidentInvestigationSummary) {
                this.incidentInvestigationSummary = incidentInvestigationSummary;
                return this;
            }

            /**
             * <p>The unique identifier of the incident to which the investigation record belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>85ea4241-798f-4684-a876-65d4f0c3****</p>
             */
            public Builder incidentUuid(String incidentUuid) {
                this.incidentUuid = incidentUuid;
                return this;
            }

            public IncidentInvestigations build() {
                return new IncidentInvestigations(this);
            } 

        } 

    }
}
