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
 * {@link ApplyAlertRuleTemplateResponseBody} extends {@link TeaModel}
 *
 * <p>ApplyAlertRuleTemplateResponseBody</p>
 */
public class ApplyAlertRuleTemplateResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private ApplyAlertRuleTemplateResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ApplyAlertRuleTemplateResponseBody create() {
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

        private Builder(ApplyAlertRuleTemplateResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The application result of the alert rule template. When executed synchronously, this includes the rule processing statistics, processing details, and information about the successfully applied templates.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The unique identifier of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>18A2B3C4-123A-4B56-8C90-00ABCDEF0123</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ApplyAlertRuleTemplateResponseBody build() {
            return new ApplyAlertRuleTemplateResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ApplyAlertRuleTemplateResponseBody} extends {@link TeaModel}
     *
     * <p>ApplyAlertRuleTemplateResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("convertFailed")
        private String convertFailed;

        @com.aliyun.core.annotation.NameInMap("data")
        private java.util.List<AlertRuleTemplate> data;

        @com.aliyun.core.annotation.NameInMap("failed")
        private String failed;

        @com.aliyun.core.annotation.NameInMap("messages")
        private java.util.List<String> messages;

        @com.aliyun.core.annotation.NameInMap("skipped")
        private String skipped;

        @com.aliyun.core.annotation.NameInMap("success")
        private String success;

        @com.aliyun.core.annotation.NameInMap("total")
        private String total;

        @com.aliyun.core.annotation.NameInMap("updated")
        private String updated;

        private Data(Builder builder) {
            this.convertFailed = builder.convertFailed;
            this.data = builder.data;
            this.failed = builder.failed;
            this.messages = builder.messages;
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
        public String getConvertFailed() {
            return this.convertFailed;
        }

        /**
         * @return data
         */
        public java.util.List<AlertRuleTemplate> getData() {
            return this.data;
        }

        /**
         * @return failed
         */
        public String getFailed() {
            return this.failed;
        }

        /**
         * @return messages
         */
        public java.util.List<String> getMessages() {
            return this.messages;
        }

        /**
         * @return skipped
         */
        public String getSkipped() {
            return this.skipped;
        }

        /**
         * @return success
         */
        public String getSuccess() {
            return this.success;
        }

        /**
         * @return total
         */
        public String getTotal() {
            return this.total;
        }

        /**
         * @return updated
         */
        public String getUpdated() {
            return this.updated;
        }

        public static final class Builder {
            private String convertFailed; 
            private java.util.List<AlertRuleTemplate> data; 
            private String failed; 
            private java.util.List<String> messages; 
            private String skipped; 
            private String success; 
            private String total; 
            private String updated; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.convertFailed = model.convertFailed;
                this.data = model.data;
                this.failed = model.failed;
                this.messages = model.messages;
                this.skipped = model.skipped;
                this.success = model.success;
                this.total = model.total;
                this.updated = model.updated;
            } 

            /**
             * <p>The number of failures recorded during the template conversion phase.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder convertFailed(String convertFailed) {
                this.convertFailed = convertFailed;
                return this;
            }

            /**
             * <p>The list of template information corresponding to the alert rules that are successfully created or updated. This list is empty when no rules are successfully created or updated.</p>
             */
            public Builder data(java.util.List<AlertRuleTemplate> data) {
                this.data = data;
                return this;
            }

            /**
             * <p>The number of alert rules that fail to be applied.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder failed(String failed) {
                this.failed = failed;
                return this;
            }

            /**
             * <p>The list of processing details, such as the reasons for filter misses or alert rule delivery failures. This list is empty when there are no details.</p>
             */
            public Builder messages(java.util.List<String> messages) {
                this.messages = messages;
                return this;
            }

            /**
             * <p>The number of alert rules that are skipped during the current processing.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder skipped(String skipped) {
                this.skipped = skipped;
                return this;
            }

            /**
             * <p>The number of alert rules that are successfully created.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder success(String success) {
                this.success = success;
                return this;
            }

            /**
             * <p>The total number of alert rules that enter the application process after conversion.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder total(String total) {
                this.total = total;
                return this;
            }

            /**
             * <p>The number of existing alert rules that are successfully updated.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder updated(String updated) {
                this.updated = updated;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
