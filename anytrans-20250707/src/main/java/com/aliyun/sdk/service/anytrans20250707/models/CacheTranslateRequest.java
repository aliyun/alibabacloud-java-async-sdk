// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.anytrans20250707.models;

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
 * {@link CacheTranslateRequest} extends {@link RequestModel}
 *
 * <p>CacheTranslateRequest</p>
 */
public class CacheTranslateRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("model")
    private String model;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("operation")
    private String operation;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("srcText")
    private String srcText;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("tgtLang")
    private String tgtLang;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("tgtText")
    private String tgtText;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("workspaceId")
    private String workspaceId;

    private CacheTranslateRequest(Builder builder) {
        super(builder);
        this.model = builder.model;
        this.operation = builder.operation;
        this.srcText = builder.srcText;
        this.tgtLang = builder.tgtLang;
        this.tgtText = builder.tgtText;
        this.workspaceId = builder.workspaceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CacheTranslateRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return model
     */
    public String getModel() {
        return this.model;
    }

    /**
     * @return operation
     */
    public String getOperation() {
        return this.operation;
    }

    /**
     * @return srcText
     */
    public String getSrcText() {
        return this.srcText;
    }

    /**
     * @return tgtLang
     */
    public String getTgtLang() {
        return this.tgtLang;
    }

    /**
     * @return tgtText
     */
    public String getTgtText() {
        return this.tgtText;
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static final class Builder extends Request.Builder<CacheTranslateRequest, Builder> {
        private String model; 
        private String operation; 
        private String srcText; 
        private String tgtLang; 
        private String tgtText; 
        private String workspaceId; 

        private Builder() {
            super();
        } 

        private Builder(CacheTranslateRequest request) {
            super(request);
            this.model = request.model;
            this.operation = request.operation;
            this.srcText = request.srcText;
            this.tgtLang = request.tgtLang;
            this.tgtText = request.tgtText;
            this.workspaceId = request.workspaceId;
        } 

        /**
         * model.
         */
        public Builder model(String model) {
            this.putBodyParameter("model", model);
            this.model = model;
            return this;
        }

        /**
         * operation.
         */
        public Builder operation(String operation) {
            this.putBodyParameter("operation", operation);
            this.operation = operation;
            return this;
        }

        /**
         * srcText.
         */
        public Builder srcText(String srcText) {
            this.putBodyParameter("srcText", srcText);
            this.srcText = srcText;
            return this;
        }

        /**
         * tgtLang.
         */
        public Builder tgtLang(String tgtLang) {
            this.putBodyParameter("tgtLang", tgtLang);
            this.tgtLang = tgtLang;
            return this;
        }

        /**
         * tgtText.
         */
        public Builder tgtText(String tgtText) {
            this.putBodyParameter("tgtText", tgtText);
            this.tgtText = tgtText;
            return this;
        }

        /**
         * workspaceId.
         */
        public Builder workspaceId(String workspaceId) {
            this.putBodyParameter("workspaceId", workspaceId);
            this.workspaceId = workspaceId;
            return this;
        }

        @Override
        public CacheTranslateRequest build() {
            return new CacheTranslateRequest(this);
        } 

    } 

}
