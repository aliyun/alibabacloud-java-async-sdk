// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dysmsapi20170525.models;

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
 * {@link QuerySmsTemplateResponseBody} extends {@link TeaModel}
 *
 * <p>QuerySmsTemplateResponseBody</p>
 */
public class QuerySmsTemplateResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("CreateDate")
    private String createDate;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("Reason")
    private String reason;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TemplateCode")
    private String templateCode;

    @com.aliyun.core.annotation.NameInMap("TemplateContent")
    private String templateContent;

    @com.aliyun.core.annotation.NameInMap("TemplateName")
    private String templateName;

    @com.aliyun.core.annotation.NameInMap("TemplateStatus")
    private Integer templateStatus;

    @com.aliyun.core.annotation.NameInMap("TemplateType")
    private Integer templateType;

    private QuerySmsTemplateResponseBody(Builder builder) {
        this.code = builder.code;
        this.createDate = builder.createDate;
        this.message = builder.message;
        this.reason = builder.reason;
        this.requestId = builder.requestId;
        this.templateCode = builder.templateCode;
        this.templateContent = builder.templateContent;
        this.templateName = builder.templateName;
        this.templateStatus = builder.templateStatus;
        this.templateType = builder.templateType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QuerySmsTemplateResponseBody create() {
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
     * @return createDate
     */
    public String getCreateDate() {
        return this.createDate;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return reason
     */
    public String getReason() {
        return this.reason;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return templateCode
     */
    public String getTemplateCode() {
        return this.templateCode;
    }

    /**
     * @return templateContent
     */
    public String getTemplateContent() {
        return this.templateContent;
    }

    /**
     * @return templateName
     */
    public String getTemplateName() {
        return this.templateName;
    }

    /**
     * @return templateStatus
     */
    public Integer getTemplateStatus() {
        return this.templateStatus;
    }

    /**
     * @return templateType
     */
    public Integer getTemplateType() {
        return this.templateType;
    }

    public static final class Builder {
        private String code; 
        private String createDate; 
        private String message; 
        private String reason; 
        private String requestId; 
        private String templateCode; 
        private String templateContent; 
        private String templateName; 
        private Integer templateStatus; 
        private Integer templateType; 

        private Builder() {
        } 

        private Builder(QuerySmsTemplateResponseBody model) {
            this.code = model.code;
            this.createDate = model.createDate;
            this.message = model.message;
            this.reason = model.reason;
            this.requestId = model.requestId;
            this.templateCode = model.templateCode;
            this.templateContent = model.templateContent;
            this.templateName = model.templateName;
            this.templateStatus = model.templateStatus;
            this.templateType = model.templateType;
        } 

        /**
         * <p>The request status code.</p>
         * <ul>
         * <li>A value of OK indicates that the request is successful.</li>
         * <li>For other error codes, see <a href="https://help.aliyun.com/document_detail/101346.html">Error codes</a>.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The time when the SMS template was created.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-06-03 10:02:34</p>
         */
        public Builder createDate(String createDate) {
            this.createDate = createDate;
            return this;
        }

        /**
         * <p>The description of the status code.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The template review remark.</p>
         * <ul>
         * <li>If the review status is <strong>Approved</strong> or <strong>Under review</strong>, Reason returns &quot;No review remark&quot;.</li>
         * <li>If the review status is <strong>Rejected</strong>, Reason returns the specific cause of the rejection.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>No review remark</p>
         */
        public Builder reason(String reason) {
            this.reason = reason;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>0A974B78-02BF-4C79-ADF3-90CFBA1B55B1</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The SMS template code.</p>
         * 
         * <strong>example:</strong>
         * <p>SMS_1525****</p>
         */
        public Builder templateCode(String templateCode) {
            this.templateCode = templateCode;
            return this;
        }

        /**
         * <p>The SMS template content.</p>
         * 
         * <strong>example:</strong>
         * <p>Dear member! Alibaba Cloud SMS wishes you a Happy New Year!</p>
         */
        public Builder templateContent(String templateContent) {
            this.templateContent = templateContent;
            return this;
        }

        /**
         * <p>The SMS template name.</p>
         * 
         * <strong>example:</strong>
         * <p>SMS notification</p>
         */
        public Builder templateName(String templateName) {
            this.templateName = templateName;
            return this;
        }

        /**
         * <p>The template review status. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Under review.</li>
         * <li><strong>1</strong>: Approved.</li>
         * <li><strong>2</strong>: Rejected. The cause of the failure is returned. Refer to <a href="https://help.aliyun.com/document_detail/65990.html">Suggestions for handling SMS review failures</a>, call the <a href="https://help.aliyun.com/document_detail/419287.html">ModifySmsTemplate</a> API operation, or modify the SMS template on the <a href="https://dysms.console.aliyun.com/domestic/text/template">Template Management</a> page.</li>
         * <li><strong>10</strong>: Review canceled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder templateStatus(Integer templateStatus) {
            this.templateStatus = templateStatus;
            return this;
        }

        /**
         * <p>The SMS type. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Verification code.</li>
         * <li><strong>1</strong>: SMS notification.</li>
         * <li><strong>2</strong>: Promotional message.</li>
         * <li><strong>3</strong>: International and Hong Kong, Macao, and Taiwan message.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder templateType(Integer templateType) {
            this.templateType = templateType;
            return this;
        }

        public QuerySmsTemplateResponseBody build() {
            return new QuerySmsTemplateResponseBody(this);
        } 

    } 

}
