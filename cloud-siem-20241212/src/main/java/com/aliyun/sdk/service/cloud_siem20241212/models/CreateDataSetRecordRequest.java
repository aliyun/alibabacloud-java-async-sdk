// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cloud_siem20241212.models;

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
 * {@link CreateDataSetRecordRequest} extends {@link RequestModel}
 *
 * <p>CreateDataSetRecordRequest</p>
 */
public class CreateDataSetRecordRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DataSetId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String dataSetId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DataSetRecordValues")
    @com.aliyun.core.annotation.Validation(required = true)
    private String dataSetRecordValues;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    private CreateDataSetRecordRequest(Builder builder) {
        super(builder);
        this.clientToken = builder.clientToken;
        this.dataSetId = builder.dataSetId;
        this.dataSetRecordValues = builder.dataSetRecordValues;
        this.lang = builder.lang;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateDataSetRecordRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return dataSetId
     */
    public String getDataSetId() {
        return this.dataSetId;
    }

    /**
     * @return dataSetRecordValues
     */
    public String getDataSetRecordValues() {
        return this.dataSetRecordValues;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    public static final class Builder extends Request.Builder<CreateDataSetRecordRequest, Builder> {
        private String clientToken; 
        private String dataSetId; 
        private String dataSetRecordValues; 
        private String lang; 

        private Builder() {
            super();
        } 

        private Builder(CreateDataSetRecordRequest request) {
            super(request);
            this.clientToken = request.clientToken;
            this.dataSetId = request.dataSetId;
            this.dataSetRecordValues = request.dataSetRecordValues;
            this.lang = request.lang;
        } 

        /**
         * <p>The optional request token. The operation checks for duplicate records based on the primary key of the dataset.</p>
         * 
         * <strong>example:</strong>
         * <p>tf-t0-3-create-record</p>
         */
        public Builder clientToken(String clientToken) {
            this.putBodyParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The ID of the dataset to which the record is written.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>dataset-demo</p>
         */
        public Builder dataSetId(String dataSetId) {
            this.putBodyParameter("DataSetId", dataSetId);
            this.dataSetId = dataSetId;
            return this;
        }

        /**
         * <p>The JSON object string, which must contain the primary key field of the dataset and its value.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;key&quot;:&quot;tf-t0-3-record&quot;,&quot;value&quot;:&quot;demo&quot;}</p>
         */
        public Builder dataSetRecordValues(String dataSetRecordValues) {
            this.putBodyParameter("DataSetRecordValues", dataSetRecordValues);
            this.dataSetRecordValues = dataSetRecordValues;
            return this;
        }

        /**
         * <p>The language type. Valid values: zh (Chinese) and en (English).</p>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder lang(String lang) {
            this.putBodyParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        @Override
        public CreateDataSetRecordRequest build() {
            return new CreateDataSetRecordRequest(this);
        } 

    } 

}
