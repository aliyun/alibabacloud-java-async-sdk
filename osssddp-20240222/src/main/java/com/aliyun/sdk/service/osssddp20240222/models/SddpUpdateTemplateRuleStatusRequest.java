// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.osssddp20240222.models;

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
 * {@link SddpUpdateTemplateRuleStatusRequest} extends {@link RequestModel}
 *
 * <p>SddpUpdateTemplateRuleStatusRequest</p>
 */
public class SddpUpdateTemplateRuleStatusRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Id")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long id;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LlmStatus")
    private Integer llmStatus;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Status")
    private Integer status;

    private SddpUpdateTemplateRuleStatusRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.id = builder.id;
        this.lang = builder.lang;
        this.llmStatus = builder.llmStatus;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SddpUpdateTemplateRuleStatusRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return id
     */
    public Long getId() {
        return this.id;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return llmStatus
     */
    public Integer getLlmStatus() {
        return this.llmStatus;
    }

    /**
     * @return status
     */
    public Integer getStatus() {
        return this.status;
    }

    public static final class Builder extends Request.Builder<SddpUpdateTemplateRuleStatusRequest, Builder> {
        private String regionId; 
        private Long id; 
        private String lang; 
        private Integer llmStatus; 
        private Integer status; 

        private Builder() {
            super();
        } 

        private Builder(SddpUpdateTemplateRuleStatusRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.id = request.id;
            this.lang = request.lang;
            this.llmStatus = request.llmStatus;
            this.status = request.status;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The ID of the recognition model. You can obtain the ID by calling SddpGetTemplate.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2601</p>
         */
        public Builder id(Long id) {
            this.putQueryParameter("Id", id);
            this.id = id;
            return this;
        }

        /**
         * <p>The language of the localizable text in the response. Common values are zh_cn (Simplified Chinese) and en_us (English).</p>
         * 
         * <strong>example:</strong>
         * <p>zh_cn</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The AI recognition switch. A value of <code>1</code> indicates that AI recognition is enabled for the model, and a value of <code>0</code> indicates that AI recognition is disabled. The model switch is managed separately by Status. If you only want to modify the model switch, you can omit this parameter to retain the existing setting.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder llmStatus(Integer llmStatus) {
            this.putQueryParameter("LlmStatus", llmStatus);
            this.llmStatus = llmStatus;
            return this;
        }

        /**
         * <p>The model switch. A value of <code>1</code> indicates that the model is enabled for recognition, and a value of <code>0</code> indicates that the model is disabled. This parameter can be used to adjust the data categories covered by the fixed recognition template for OSS. If you only want to modify the AI recognition switch, you can omit this parameter to retain the existing setting.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder status(Integer status) {
            this.putQueryParameter("Status", status);
            this.status = status;
            return this;
        }

        @Override
        public SddpUpdateTemplateRuleStatusRequest build() {
            return new SddpUpdateTemplateRuleStatusRequest(this);
        } 

    } 

}
