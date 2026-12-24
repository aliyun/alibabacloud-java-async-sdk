// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.qwen2bscan20261109.models;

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
 * {@link QwenScanDocRequest} extends {@link RequestModel}
 *
 * <p>QwenScanDocRequest</p>
 */
public class QwenScanDocRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("dataBase64")
    private String dataBase64;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("dataType")
    private String dataType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("dataUrl")
    private String dataUrl;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("inputConfigs")
    private String inputConfigs;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("serviceOption")
    private String serviceOption;

    private QwenScanDocRequest(Builder builder) {
        super(builder);
        this.dataBase64 = builder.dataBase64;
        this.dataType = builder.dataType;
        this.dataUrl = builder.dataUrl;
        this.inputConfigs = builder.inputConfigs;
        this.serviceOption = builder.serviceOption;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QwenScanDocRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return dataBase64
     */
    public String getDataBase64() {
        return this.dataBase64;
    }

    /**
     * @return dataType
     */
    public String getDataType() {
        return this.dataType;
    }

    /**
     * @return dataUrl
     */
    public String getDataUrl() {
        return this.dataUrl;
    }

    /**
     * @return inputConfigs
     */
    public String getInputConfigs() {
        return this.inputConfigs;
    }

    /**
     * @return serviceOption
     */
    public String getServiceOption() {
        return this.serviceOption;
    }

    public static final class Builder extends Request.Builder<QwenScanDocRequest, Builder> {
        private String dataBase64; 
        private String dataType; 
        private String dataUrl; 
        private String inputConfigs; 
        private String serviceOption; 

        private Builder() {
            super();
        } 

        private Builder(QwenScanDocRequest request) {
            super(request);
            this.dataBase64 = request.dataBase64;
            this.dataType = request.dataType;
            this.dataUrl = request.dataUrl;
            this.inputConfigs = request.inputConfigs;
            this.serviceOption = request.serviceOption;
        } 

        /**
         * dataBase64.
         */
        public Builder dataBase64(String dataBase64) {
            this.putBodyParameter("dataBase64", dataBase64);
            this.dataBase64 = dataBase64;
            return this;
        }

        /**
         * dataType.
         */
        public Builder dataType(String dataType) {
            this.putBodyParameter("dataType", dataType);
            this.dataType = dataType;
            return this;
        }

        /**
         * dataUrl.
         */
        public Builder dataUrl(String dataUrl) {
            this.putBodyParameter("dataUrl", dataUrl);
            this.dataUrl = dataUrl;
            return this;
        }

        /**
         * inputConfigs.
         */
        public Builder inputConfigs(String inputConfigs) {
            this.putBodyParameter("inputConfigs", inputConfigs);
            this.inputConfigs = inputConfigs;
            return this;
        }

        /**
         * serviceOption.
         */
        public Builder serviceOption(String serviceOption) {
            this.putBodyParameter("serviceOption", serviceOption);
            this.serviceOption = serviceOption;
            return this;
        }

        @Override
        public QwenScanDocRequest build() {
            return new QwenScanDocRequest(this);
        } 

    } 

}
