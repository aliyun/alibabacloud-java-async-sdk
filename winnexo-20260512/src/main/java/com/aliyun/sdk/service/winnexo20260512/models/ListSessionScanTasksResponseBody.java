// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.winnexo20260512.models;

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
 * {@link ListSessionScanTasksResponseBody} extends {@link TeaModel}
 *
 * <p>ListSessionScanTasksResponseBody</p>
 */
public class ListSessionScanTasksResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("items")
    private java.util.List<Items> items;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("pageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.NameInMap("pageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("total")
    private Integer total;

    private ListSessionScanTasksResponseBody(Builder builder) {
        this.code = builder.code;
        this.items = builder.items;
        this.message = builder.message;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.total = builder.total;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListSessionScanTasksResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return items
     */
    public java.util.List<Items> getItems() {
        return this.items;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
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
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return total
     */
    public Integer getTotal() {
        return this.total;
    }

    public static final class Builder {
        private String code; 
        private java.util.List<Items> items; 
        private String message; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String requestId; 
        private Integer total; 

        private Builder() {
        } 

        private Builder(ListSessionScanTasksResponseBody model) {
            this.code = model.code;
            this.items = model.items;
            this.message = model.message;
            this.pageNumber = model.pageNumber;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.total = model.total;
        } 

        /**
         * <p>The business status code. A value of 200 indicates success. A backend error code such as ERR.* or InvalidParameter.* indicates failure.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The list of session scan tasks.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;definitionId&quot;:&quot;1024&quot;,&quot;name&quot;:&quot;Weekly Feedback Analysis&quot;,&quot;analysisType&quot;:&quot;CUSTOM_ANALYSIS&quot;,&quot;scenario&quot;:&quot;FEEDBACK&quot;,&quot;executionMode&quot;:&quot;MANUAL&quot;,&quot;version&quot;:1,&quot;scheduleEnabled&quot;:false}]</p>
         */
        public Builder items(java.util.List<Items> items) {
            this.items = items;
            return this;
        }

        /**
         * <p>The error message. This parameter is empty if the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The page number. Pages start from 1. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries per page. Valid values: 1 to 100. Default value: 20.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The request tracking ID.</p>
         * 
         * <strong>example:</strong>
         * <p>019FF406-1B10-0065-A97D-2D1920C2A03D</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of records visible based on the current permissions and filter conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder total(Integer total) {
            this.total = total;
            return this;
        }

        public ListSessionScanTasksResponseBody build() {
            return new ListSessionScanTasksResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListSessionScanTasksResponseBody} extends {@link TeaModel}
     *
     * <p>ListSessionScanTasksResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("analysisType")
        private String analysisType;

        @com.aliyun.core.annotation.NameInMap("definitionId")
        private String definitionId;

        @com.aliyun.core.annotation.NameInMap("executionMode")
        private String executionMode;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("nextRunAt")
        private String nextRunAt;

        @com.aliyun.core.annotation.NameInMap("scenario")
        private String scenario;

        @com.aliyun.core.annotation.NameInMap("scheduleEnabled")
        private Boolean scheduleEnabled;

        @com.aliyun.core.annotation.NameInMap("updatedAt")
        private String updatedAt;

        @com.aliyun.core.annotation.NameInMap("version")
        private Integer version;

        private Items(Builder builder) {
            this.analysisType = builder.analysisType;
            this.definitionId = builder.definitionId;
            this.executionMode = builder.executionMode;
            this.name = builder.name;
            this.nextRunAt = builder.nextRunAt;
            this.scenario = builder.scenario;
            this.scheduleEnabled = builder.scheduleEnabled;
            this.updatedAt = builder.updatedAt;
            this.version = builder.version;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return analysisType
         */
        public String getAnalysisType() {
            return this.analysisType;
        }

        /**
         * @return definitionId
         */
        public String getDefinitionId() {
            return this.definitionId;
        }

        /**
         * @return executionMode
         */
        public String getExecutionMode() {
            return this.executionMode;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return nextRunAt
         */
        public String getNextRunAt() {
            return this.nextRunAt;
        }

        /**
         * @return scenario
         */
        public String getScenario() {
            return this.scenario;
        }

        /**
         * @return scheduleEnabled
         */
        public Boolean getScheduleEnabled() {
            return this.scheduleEnabled;
        }

        /**
         * @return updatedAt
         */
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        /**
         * @return version
         */
        public Integer getVersion() {
            return this.version;
        }

        public static final class Builder {
            private String analysisType; 
            private String definitionId; 
            private String executionMode; 
            private String name; 
            private String nextRunAt; 
            private String scenario; 
            private Boolean scheduleEnabled; 
            private String updatedAt; 
            private Integer version; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.analysisType = model.analysisType;
                this.definitionId = model.definitionId;
                this.executionMode = model.executionMode;
                this.name = model.name;
                this.nextRunAt = model.nextRunAt;
                this.scenario = model.scenario;
                this.scheduleEnabled = model.scheduleEnabled;
                this.updatedAt = model.updatedAt;
                this.version = model.version;
            } 

            /**
             * <p>The analysis type. Valid values:</p>
             * <ul>
             * <li>SEMANTIC: semantic optimization.</li>
             * <li>CUSTOM_ANALYSIS: custom analysis.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>CUSTOM_ANALYSIS</p>
             */
            public Builder analysisType(String analysisType) {
                this.analysisType = analysisType;
                return this;
            }

            /**
             * <p>The task definition ID, which is returned when a task is created or listed. The value is a string representing a positive integer.</p>
             * 
             * <strong>example:</strong>
             * <p>1024</p>
             */
            public Builder definitionId(String definitionId) {
                this.definitionId = definitionId;
                return this;
            }

            /**
             * <p>The execution mode. Valid values:</p>
             * <ul>
             * <li>MANUAL: manual.</li>
             * <li>SCHEDULED: scheduled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>MANUAL</p>
             */
            public Builder executionMode(String executionMode) {
                this.executionMode = executionMode;
                return this;
            }

            /**
             * <p>The task name. The length is 1 to 30 characters after leading and trailing spaces are removed.</p>
             * 
             * <strong>example:</strong>
             * <p>Weekly Feedback Analysis</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The next scheduled execution time. The time is displayed in UTC. This parameter is empty if the scheduled plan is disabled.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-21T01:00:00Z</p>
             */
            public Builder nextRunAt(String nextRunAt) {
                this.nextRunAt = nextRunAt;
                return this;
            }

            /**
             * <p>The analysis scenario. Valid values:</p>
             * <ul>
             * <li>GENERAL: general analysis. This is the default value.</li>
             * <li>FEEDBACK: thumbs-up and thumbs-down analysis.</li>
             * <li>CREDIT: actual deduction analysis.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>FEEDBACK</p>
             */
            public Builder scenario(String scenario) {
                this.scenario = scenario;
                return this;
            }

            /**
             * <p>Indicates whether the scheduled plan is enabled. If disabled, scheduled execution is not triggered.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder scheduleEnabled(Boolean scheduleEnabled) {
                this.scheduleEnabled = scheduleEnabled;
                return this;
            }

            /**
             * <p>The time when the configuration was last updated. The time is displayed in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-14T01:00:00Z</p>
             */
            public Builder updatedAt(String updatedAt) {
                this.updatedAt = updatedAt;
                return this;
            }

            /**
             * <p>The current task version. Specify the version number returned by the latest query when you update the task.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder version(Integer version) {
                this.version = version;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
}
