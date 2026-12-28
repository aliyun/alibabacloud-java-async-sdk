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
 * {@link ListAlertRuleTemplatesResponseBody} extends {@link TeaModel}
 *
 * <p>ListAlertRuleTemplatesResponseBody</p>
 */
public class ListAlertRuleTemplatesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private java.util.List<Data> data;

    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("totalCount")
    private Integer totalCount;

    private ListAlertRuleTemplatesResponseBody(Builder builder) {
        this.data = builder.data;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAlertRuleTemplatesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public java.util.List<Data> getData() {
        return this.data;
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

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private java.util.List<Data> data; 
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(ListAlertRuleTemplatesResponseBody model) {
            this.data = model.data;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The list of alert rule templates.</p>
         */
        public Builder data(java.util.List<Data> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The maximum number of results to return.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token used to query the next page. The string before the first hyphen is the page number of the next page. When you query the next page, use this page number as the value of the nextToken request parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>2-42d8-4f3c-8a17-5b2d4061f9ce</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>264C3E89-XXXX-XXXX-XXXX-CE9C2196C7DC</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>417</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListAlertRuleTemplatesResponseBody build() {
            return new ListAlertRuleTemplatesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListAlertRuleTemplatesResponseBody} extends {@link TeaModel}
     *
     * <p>ListAlertRuleTemplatesResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("alertRuleTemplateId")
        private String alertRuleTemplateId;

        @com.aliyun.core.annotation.NameInMap("annotationsCn")
        private java.util.Map<String, String> annotationsCn;

        @com.aliyun.core.annotation.NameInMap("annotationsEn")
        private java.util.Map<String, String> annotationsEn;

        @com.aliyun.core.annotation.NameInMap("bizSource")
        private String bizSource;

        @com.aliyun.core.annotation.NameInMap("condition")
        private AlertRuleCondition condition;

        @com.aliyun.core.annotation.NameInMap("datasource")
        private AlertRuleDataSource datasource;

        @com.aliyun.core.annotation.NameInMap("descriptionCn")
        private String descriptionCn;

        @com.aliyun.core.annotation.NameInMap("descriptionEn")
        private String descriptionEn;

        @com.aliyun.core.annotation.NameInMap("displayNameCn")
        private String displayNameCn;

        @com.aliyun.core.annotation.NameInMap("displayNameEn")
        private String displayNameEn;

        @com.aliyun.core.annotation.NameInMap("interval")
        private Long interval;

        @com.aliyun.core.annotation.NameInMap("labels")
        private java.util.Map<String, String> labels;

        @com.aliyun.core.annotation.NameInMap("level")
        private String level;

        @com.aliyun.core.annotation.NameInMap("messageCn")
        private String messageCn;

        @com.aliyun.core.annotation.NameInMap("messageEn")
        private String messageEn;

        @com.aliyun.core.annotation.NameInMap("query")
        private AlertRuleQuery query;

        private Data(Builder builder) {
            this.alertRuleTemplateId = builder.alertRuleTemplateId;
            this.annotationsCn = builder.annotationsCn;
            this.annotationsEn = builder.annotationsEn;
            this.bizSource = builder.bizSource;
            this.condition = builder.condition;
            this.datasource = builder.datasource;
            this.descriptionCn = builder.descriptionCn;
            this.descriptionEn = builder.descriptionEn;
            this.displayNameCn = builder.displayNameCn;
            this.displayNameEn = builder.displayNameEn;
            this.interval = builder.interval;
            this.labels = builder.labels;
            this.level = builder.level;
            this.messageCn = builder.messageCn;
            this.messageEn = builder.messageEn;
            this.query = builder.query;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return alertRuleTemplateId
         */
        public String getAlertRuleTemplateId() {
            return this.alertRuleTemplateId;
        }

        /**
         * @return annotationsCn
         */
        public java.util.Map<String, String> getAnnotationsCn() {
            return this.annotationsCn;
        }

        /**
         * @return annotationsEn
         */
        public java.util.Map<String, String> getAnnotationsEn() {
            return this.annotationsEn;
        }

        /**
         * @return bizSource
         */
        public String getBizSource() {
            return this.bizSource;
        }

        /**
         * @return condition
         */
        public AlertRuleCondition getCondition() {
            return this.condition;
        }

        /**
         * @return datasource
         */
        public AlertRuleDataSource getDatasource() {
            return this.datasource;
        }

        /**
         * @return descriptionCn
         */
        public String getDescriptionCn() {
            return this.descriptionCn;
        }

        /**
         * @return descriptionEn
         */
        public String getDescriptionEn() {
            return this.descriptionEn;
        }

        /**
         * @return displayNameCn
         */
        public String getDisplayNameCn() {
            return this.displayNameCn;
        }

        /**
         * @return displayNameEn
         */
        public String getDisplayNameEn() {
            return this.displayNameEn;
        }

        /**
         * @return interval
         */
        public Long getInterval() {
            return this.interval;
        }

        /**
         * @return labels
         */
        public java.util.Map<String, String> getLabels() {
            return this.labels;
        }

        /**
         * @return level
         */
        public String getLevel() {
            return this.level;
        }

        /**
         * @return messageCn
         */
        public String getMessageCn() {
            return this.messageCn;
        }

        /**
         * @return messageEn
         */
        public String getMessageEn() {
            return this.messageEn;
        }

        /**
         * @return query
         */
        public AlertRuleQuery getQuery() {
            return this.query;
        }

        public static final class Builder {
            private String alertRuleTemplateId; 
            private java.util.Map<String, String> annotationsCn; 
            private java.util.Map<String, String> annotationsEn; 
            private String bizSource; 
            private AlertRuleCondition condition; 
            private AlertRuleDataSource datasource; 
            private String descriptionCn; 
            private String descriptionEn; 
            private String displayNameCn; 
            private String displayNameEn; 
            private Long interval; 
            private java.util.Map<String, String> labels; 
            private String level; 
            private String messageCn; 
            private String messageEn; 
            private AlertRuleQuery query; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.alertRuleTemplateId = model.alertRuleTemplateId;
                this.annotationsCn = model.annotationsCn;
                this.annotationsEn = model.annotationsEn;
                this.bizSource = model.bizSource;
                this.condition = model.condition;
                this.datasource = model.datasource;
                this.descriptionCn = model.descriptionCn;
                this.descriptionEn = model.descriptionEn;
                this.displayNameCn = model.displayNameCn;
                this.displayNameEn = model.displayNameEn;
                this.interval = model.interval;
                this.labels = model.labels;
                this.level = model.level;
                this.messageCn = model.messageCn;
                this.messageEn = model.messageEn;
                this.query = model.query;
            } 

            /**
             * <p>The unique ID of the alert rule template.</p>
             * 
             * <strong>example:</strong>
             * <p>a1b2c3d4-e5f6-7890-1234-567890abcdef</p>
             */
            public Builder alertRuleTemplateId(String alertRuleTemplateId) {
                this.alertRuleTemplateId = alertRuleTemplateId;
                return this;
            }

            /**
             * <p>The Chinese annotations in key-value pair format.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;_cms_rule_template_group&quot;:&quot;ActionTrail&quot;}</p>
             */
            public Builder annotationsCn(java.util.Map<String, String> annotationsCn) {
                this.annotationsCn = annotationsCn;
                return this;
            }

            /**
             * <p>The English annotations in key-value pair format.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;_cms_rule_template_group&quot;:&quot;actiontrail&quot;}</p>
             */
            public Builder annotationsEn(java.util.Map<String, String> annotationsEn) {
                this.annotationsEn = annotationsEn;
                return this;
            }

            /**
             * <p>The business source (monitoring type), which identifies the business source of the rule.</p>
             * 
             * <strong>example:</strong>
             * <p>log_audit</p>
             */
            public Builder bizSource(String bizSource) {
                this.bizSource = bizSource;
                return this;
            }

            /**
             * <p>The condition configuration of the alert rule. The fields contained in this configuration object depend on the condition type specified by the type field. Different condition types apply to different fields.</p>
             */
            public Builder condition(AlertRuleCondition condition) {
                this.condition = condition;
                return this;
            }

            /**
             * <p>The datasource config of the alert rule. The fields contained in this configuration object depend on the data source type specified by the type field. Different data source types apply to different fields.</p>
             */
            public Builder datasource(AlertRuleDataSource datasource) {
                this.datasource = datasource;
                return this;
            }

            /**
             * <p>The Chinese description.</p>
             * 
             * <strong>example:</strong>
             * <p>An alert is triggered when the CPU usage exceeds 80%</p>
             */
            public Builder descriptionCn(String descriptionCn) {
                this.descriptionCn = descriptionCn;
                return this;
            }

            /**
             * <p>The English description.</p>
             * 
             * <strong>example:</strong>
             * <p>Trigger alert when CPU usage exceeds 80%</p>
             */
            public Builder descriptionEn(String descriptionEn) {
                this.descriptionEn = descriptionEn;
                return this;
            }

            /**
             * <p>The Chinese display name.</p>
             * 
             * <strong>example:</strong>
             * <p>高CPU使用率告警</p>
             */
            public Builder displayNameCn(String displayNameCn) {
                this.displayNameCn = displayNameCn;
                return this;
            }

            /**
             * <p>The English display name.</p>
             * 
             * <strong>example:</strong>
             * <p>High CPU Usage Alert</p>
             */
            public Builder displayNameEn(String displayNameEn) {
                this.displayNameEn = displayNameEn;
                return this;
            }

            /**
             * <p>The alert check interval, in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>60</p>
             */
            public Builder interval(Long interval) {
                this.interval = interval;
                return this;
            }

            /**
             * <p>The labels of the alert rule, which can be used for a filtered query of active rules or alert events generated by the rule.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;_cms_log_audit_rule_type&quot;:&quot;actiontrail&quot;,&quot;_cms_log_audit_rule_template_id&quot;:&quot;console_login_fail&quot;,&quot;_cms_log_audit_rule_threat_type&quot;:&quot;brute_force&quot;}</p>
             */
            public Builder labels(java.util.Map<String, String> labels) {
                this.labels = labels;
                return this;
            }

            /**
             * <p>The alert level.</p>
             * 
             * <strong>example:</strong>
             * <p>INFO</p>
             */
            public Builder level(String level) {
                this.level = level;
                return this;
            }

            /**
             * <p>The alert message in Chinese.</p>
             * 
             * <strong>example:</strong>
             * <p>服务器 [i-xxxxxx] 的 CPU 使用率达到 85%</p>
             */
            public Builder messageCn(String messageCn) {
                this.messageCn = messageCn;
                return this;
            }

            /**
             * <p>The alert message in English.</p>
             * 
             * <strong>example:</strong>
             * <p>Server [i-xxxxxx] CPU usage reached 85%</p>
             */
            public Builder messageEn(String messageEn) {
                this.messageEn = messageEn;
                return this;
            }

            /**
             * <p>The query configuration of the alert rule. The fields contained in this configuration object depend on the query type specified by the type field. Different query types apply to different fields.</p>
             */
            public Builder query(AlertRuleQuery query) {
                this.query = query;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
