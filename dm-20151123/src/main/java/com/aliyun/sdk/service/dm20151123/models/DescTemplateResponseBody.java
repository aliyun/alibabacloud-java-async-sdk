// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dm20151123.models;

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
 * {@link DescTemplateResponseBody} extends {@link TeaModel}
 *
 * <p>DescTemplateResponseBody</p>
 */
public class DescTemplateResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("CreateTime")
    private String createTime;

    @com.aliyun.core.annotation.NameInMap("Remark")
    private String remark;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SmsContent")
    private String smsContent;

    @com.aliyun.core.annotation.NameInMap("SmsType")
    private String smsType;

    @com.aliyun.core.annotation.NameInMap("TemplateName")
    private String templateName;

    @com.aliyun.core.annotation.NameInMap("TemplateNickName")
    private String templateNickName;

    @com.aliyun.core.annotation.NameInMap("TemplateStatus")
    private String templateStatus;

    @com.aliyun.core.annotation.NameInMap("TemplateSubject")
    private String templateSubject;

    @com.aliyun.core.annotation.NameInMap("TemplateText")
    private String templateText;

    @com.aliyun.core.annotation.NameInMap("TemplateType")
    private String templateType;

    private DescTemplateResponseBody(Builder builder) {
        this.createTime = builder.createTime;
        this.remark = builder.remark;
        this.requestId = builder.requestId;
        this.smsContent = builder.smsContent;
        this.smsType = builder.smsType;
        this.templateName = builder.templateName;
        this.templateNickName = builder.templateNickName;
        this.templateStatus = builder.templateStatus;
        this.templateSubject = builder.templateSubject;
        this.templateText = builder.templateText;
        this.templateType = builder.templateType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescTemplateResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return createTime
     */
    public String getCreateTime() {
        return this.createTime;
    }

    /**
     * @return remark
     */
    public String getRemark() {
        return this.remark;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return smsContent
     */
    public String getSmsContent() {
        return this.smsContent;
    }

    /**
     * @return smsType
     */
    public String getSmsType() {
        return this.smsType;
    }

    /**
     * @return templateName
     */
    public String getTemplateName() {
        return this.templateName;
    }

    /**
     * @return templateNickName
     */
    public String getTemplateNickName() {
        return this.templateNickName;
    }

    /**
     * @return templateStatus
     */
    public String getTemplateStatus() {
        return this.templateStatus;
    }

    /**
     * @return templateSubject
     */
    public String getTemplateSubject() {
        return this.templateSubject;
    }

    /**
     * @return templateText
     */
    public String getTemplateText() {
        return this.templateText;
    }

    /**
     * @return templateType
     */
    public String getTemplateType() {
        return this.templateType;
    }

    public static final class Builder {
        private String createTime; 
        private String remark; 
        private String requestId; 
        private String smsContent; 
        private String smsType; 
        private String templateName; 
        private String templateNickName; 
        private String templateStatus; 
        private String templateSubject; 
        private String templateText; 
        private String templateType; 

        private Builder() {
        } 

        private Builder(DescTemplateResponseBody model) {
            this.createTime = model.createTime;
            this.remark = model.remark;
            this.requestId = model.requestId;
            this.smsContent = model.smsContent;
            this.smsType = model.smsType;
            this.templateName = model.templateName;
            this.templateNickName = model.templateNickName;
            this.templateStatus = model.templateStatus;
            this.templateSubject = model.templateSubject;
            this.templateText = model.templateText;
            this.templateType = model.templateType;
        } 

        /**
         * <p>The time when the template was created.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-11-14T13:28Z</p>
         */
        public Builder createTime(String createTime) {
            this.createTime = createTime;
            return this;
        }

        /**
         * <p>Deprecated. Retained for backward compatibility.</p>
         * 
         * <strong>example:</strong>
         * <p>Abandoned, historical reasons for compatibility</p>
         */
        public Builder remark(String remark) {
            this.remark = remark;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>95xxx5F</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Deprecated. Retained for backward compatibility.</p>
         * 
         * <strong>example:</strong>
         * <p>Abandoned, historical reasons for compatibility</p>
         */
        public Builder smsContent(String smsContent) {
            this.smsContent = smsContent;
            return this;
        }

        /**
         * <p>Deprecated. Retained for backward compatibility.</p>
         * 
         * <strong>example:</strong>
         * <p>Abandoned, historical reasons for compatibility</p>
         */
        public Builder smsType(String smsType) {
            this.smsType = smsType;
            return this;
        }

        /**
         * <p>The template name.</p>
         * 
         * <strong>example:</strong>
         * <p>test1</p>
         */
        public Builder templateName(String templateName) {
            this.templateName = templateName;
            return this;
        }

        /**
         * <p>Deprecated. Retained for backward compatibility.</p>
         * 
         * <strong>example:</strong>
         * <p>Abandoned, historical reasons for compatibility</p>
         */
        public Builder templateNickName(String templateNickName) {
            this.templateNickName = templateNickName;
            return this;
        }

        /**
         * <p>The template status. Valid values:</p>
         * <ul>
         * <li>0: draft.</li>
         * <li>1: pending review.</li>
         * <li>2: approved.</li>
         * <li>3: rejected.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder templateStatus(String templateStatus) {
            this.templateStatus = templateStatus;
            return this;
        }

        /**
         * <p>The template subject, which is used to compose the email subject.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder templateSubject(String templateSubject) {
            this.templateSubject = templateSubject;
            return this;
        }

        /**
         * <p>The template content.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder templateText(String templateText) {
            this.templateText = templateText;
            return this;
        }

        /**
         * <p>Deprecated. Retained for backward compatibility.</p>
         * 
         * <strong>example:</strong>
         * <p>Abandoned, historical reasons for compatibility</p>
         */
        public Builder templateType(String templateType) {
            this.templateType = templateType;
            return this;
        }

        public DescTemplateResponseBody build() {
            return new DescTemplateResponseBody(this);
        } 

    } 

}
