// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link UpdateAlertRuleTemplateArmsSyncResponseBody} extends {@link TeaModel}
 *
 * <p>UpdateAlertRuleTemplateArmsSyncResponseBody</p>
 */
public class UpdateAlertRuleTemplateArmsSyncResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private UpdateAlertRuleTemplateArmsSyncResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateAlertRuleTemplateArmsSyncResponseBody create() {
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

        private Builder(UpdateAlertRuleTemplateArmsSyncResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The synchronization statistics for ARMS alert rule templates.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>d29a5326-8f4c-4b6c-9131-15c8f5a9bc50</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public UpdateAlertRuleTemplateArmsSyncResponseBody build() {
            return new UpdateAlertRuleTemplateArmsSyncResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link UpdateAlertRuleTemplateArmsSyncResponseBody} extends {@link TeaModel}
     *
     * <p>UpdateAlertRuleTemplateArmsSyncResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("convertFailed")
        private Integer convertFailed;

        @com.aliyun.core.annotation.NameInMap("failed")
        private Integer failed;

        @com.aliyun.core.annotation.NameInMap("skipped")
        private Integer skipped;

        @com.aliyun.core.annotation.NameInMap("success")
        private Integer success;

        @com.aliyun.core.annotation.NameInMap("total")
        private Integer total;

        @com.aliyun.core.annotation.NameInMap("updated")
        private Integer updated;

        private Data(Builder builder) {
            this.convertFailed = builder.convertFailed;
            this.failed = builder.failed;
            this.skipped = builder.skipped;
            this.success = builder.success;
            this.total = builder.total;
            this.updated = builder.updated;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return convertFailed
         */
        public Integer getConvertFailed() {
            return this.convertFailed;
        }

        /**
         * @return failed
         */
        public Integer getFailed() {
            return this.failed;
        }

        /**
         * @return skipped
         */
        public Integer getSkipped() {
            return this.skipped;
        }

        /**
         * @return success
         */
        public Integer getSuccess() {
            return this.success;
        }

        /**
         * @return total
         */
        public Integer getTotal() {
            return this.total;
        }

        /**
         * @return updated
         */
        public Integer getUpdated() {
            return this.updated;
        }

        public static final class Builder {
            private Integer convertFailed; 
            private Integer failed; 
            private Integer skipped; 
            private Integer success; 
            private Integer total; 
            private Integer updated; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.convertFailed = model.convertFailed;
                this.failed = model.failed;
                this.skipped = model.skipped;
                this.success = model.success;
                this.total = model.total;
                this.updated = model.updated;
            } 

            /**
             * <p>The number of ARMS alert rule templates that failed to be converted to CloudMonitor 2.0 templates.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder convertFailed(Integer convertFailed) {
                this.convertFailed = convertFailed;
                return this;
            }

            /**
             * <p>The number of ARMS alert rule templates for which exceptions occurred when querying, creating, or updating CloudMonitor 2.0 templates.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder failed(Integer failed) {
                this.failed = failed;
                return this;
            }

            /**
             * <p>The number of ARMS alert rule templates skipped during the synchronization.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder skipped(Integer skipped) {
                this.skipped = skipped;
                return this;
            }

            /**
             * <p>The number of CloudMonitor 2.0 alert rule templates created during the synchronization.</p>
             * 
             * <strong>example:</strong>
             * <p>6</p>
             */
            public Builder success(Integer success) {
                this.success = success;
                return this;
            }

            /**
             * <p>The total number of ARMS alert rule templates under the current user queried at the beginning of the synchronization.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder total(Integer total) {
                this.total = total;
                return this;
            }

            /**
             * <p>The number of existing CloudMonitor 2.0 alert rule templates updated during the synchronization.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder updated(Integer updated) {
                this.updated = updated;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
