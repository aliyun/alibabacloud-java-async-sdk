// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.adb20211201.models;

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
 * {@link CancelOperatorTaskResponseBody} extends {@link TeaModel}
 *
 * <p>CancelOperatorTaskResponseBody</p>
 */
public class CancelOperatorTaskResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private CancelOperatorTaskResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CancelOperatorTaskResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Data data; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(CancelOperatorTaskResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The returned data.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *     &quot;Success&quot;: true,
         *     &quot;TraceId&quot;: &quot;tr_1f2e3d4c5b6a&quot;,
         *     &quot;TaskId&quot;: &quot;op_4d5e6f708192a3b4c5d6e7f89f1c2b3a&quot;,
         *     &quot;Status&quot;: &quot;RUNNING&quot;,
         *     &quot;Results&quot;: [
         *       {&quot;Id&quot;:&quot;item_0&quot;,&quot;CancelResult&quot;:&quot;CANCELLED&quot;},
         *       {&quot;Id&quot;:&quot;item_1&quot;,&quot;CancelResult&quot;:&quot;TOO_LATE&quot;},
         *       {&quot;Id&quot;:&quot;item_2&quot;,&quot;CancelResult&quot;:&quot;ALREADY_TERMINAL&quot;}
         *     ]
         *   }</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>1AD222E9-E606-4A42-BF6D-8A4442913CEF</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public CancelOperatorTaskResponseBody build() {
            return new CancelOperatorTaskResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link CancelOperatorTaskResponseBody} extends {@link TeaModel}
     *
     * <p>CancelOperatorTaskResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Error")
        private Object error;

        @com.aliyun.core.annotation.NameInMap("Results")
        private Object results;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("Success")
        private Boolean success;

        @com.aliyun.core.annotation.NameInMap("TaskId")
        private String taskId;

        @com.aliyun.core.annotation.NameInMap("TraceId")
        private String traceId;

        private Data(Builder builder) {
            this.error = builder.error;
            this.results = builder.results;
            this.status = builder.status;
            this.success = builder.success;
            this.taskId = builder.taskId;
            this.traceId = builder.traceId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return error
         */
        public Object getError() {
            return this.error;
        }

        /**
         * @return results
         */
        public Object getResults() {
            return this.results;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return success
         */
        public Boolean getSuccess() {
            return this.success;
        }

        /**
         * @return taskId
         */
        public String getTaskId() {
            return this.taskId;
        }

        /**
         * @return traceId
         */
        public String getTraceId() {
            return this.traceId;
        }

        public static final class Builder {
            private Object error; 
            private Object results; 
            private String status; 
            private Boolean success; 
            private String taskId; 
            private String traceId; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.error = model.error;
                this.results = model.results;
                this.status = model.status;
                this.success = model.success;
                this.taskId = model.taskId;
                this.traceId = model.traceId;
            } 

            /**
             * <p>The error message.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;Code&quot;:&quot;INVALID_ARGUMENT&quot;,&quot;Message&quot;:&quot;unknown item_ids for task &quot;op_4d5e6f708192a3b4c5d6e7f89f1c2b3a&quot;&quot;}</p>
             */
            public Builder error(Object error) {
                this.error = error;
                return this;
            }

            /**
             * <p>The list of cancellation results.</p>
             * 
             * <strong>example:</strong>
             * <p>[
             *       {&quot;Id&quot;:&quot;item_0&quot;,&quot;CancelResult&quot;:&quot;CANCELLED&quot;},
             *       {&quot;Id&quot;:&quot;item_1&quot;,&quot;CancelResult&quot;:&quot;TOO_LATE&quot;},
             *       {&quot;Id&quot;:&quot;item_2&quot;,&quot;CancelResult&quot;:&quot;ALREADY_TERMINAL&quot;}
             *     ]</p>
             */
            public Builder results(Object results) {
                this.results = results;
                return this;
            }

            /**
             * <p>The recalculated aggregated status of the task after cancellation. Valid values: PENDING, RUNNING, SUCCEEDED, PARTIAL, FAILED, and CANCELLED. If there are still pending or running items, the value is RUNNING. If all items are canceled, the value is CANCELLED. If there is a mix of terminal states, the value is PARTIAL. It is returned only when the operation is successful.</p>
             * 
             * <strong>example:</strong>
             * <p>PARTIAL</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>Indicates whether the business operation is successful. If the value is true, the cancellation results for individual items are returned. If the value is false, a business error envelope is returned. In this case, Data contains only Success, TraceId, and Error, and the HTTP status code remains 200. The failure to cancel a single item does not count as a business failure and is indicated by Results[].CancelResult.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder success(Boolean success) {
                this.success = success;
                return this;
            }

            /**
             * <p>The ID of the task, in the format of op_ followed by a 32-character hexadecimal string, totaling 35 characters. It is returned only when the operation is successful.</p>
             * 
             * <strong>example:</strong>
             * <p>op_9f1c2b3a4d5e6f708192a3b4c5d6e7f8</p>
             */
            public Builder taskId(String taskId) {
                this.taskId = taskId;
                return this;
            }

            /**
             * <p>The backend Tracing Analysis ID, in the format of tr_ followed by a 12-character hexadecimal string. It is returned for both successful and failed business operations.</p>
             * 
             * <strong>example:</strong>
             * <p>tr_1a2b3c4d5e6f</p>
             */
            public Builder traceId(String traceId) {
                this.traceId = traceId;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
