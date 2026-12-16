// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link DescribeSasLeftConditionRequest} extends {@link RequestModel}
 *
 * <p>DescribeSasLeftConditionRequest</p>
 */
public class DescribeSasLeftConditionRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ConditionType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String conditionType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FilterConditions")
    private String filterConditions;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourceIp")
    private String sourceIp;

    private DescribeSasLeftConditionRequest(Builder builder) {
        super(builder);
        this.conditionType = builder.conditionType;
        this.filterConditions = builder.filterConditions;
        this.lang = builder.lang;
        this.sourceIp = builder.sourceIp;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSasLeftConditionRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return conditionType
     */
    public String getConditionType() {
        return this.conditionType;
    }

    /**
     * @return filterConditions
     */
    public String getFilterConditions() {
        return this.filterConditions;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return sourceIp
     */
    public String getSourceIp() {
        return this.sourceIp;
    }

    public static final class Builder extends Request.Builder<DescribeSasLeftConditionRequest, Builder> {
        private String conditionType; 
        private String filterConditions; 
        private String lang; 
        private String sourceIp; 

        private Builder() {
            super();
        } 

        private Builder(DescribeSasLeftConditionRequest request) {
            super(request);
            this.conditionType = request.conditionType;
            this.filterConditions = request.filterConditions;
            this.lang = request.lang;
            this.sourceIp = request.sourceIp;
        } 

        /**
         * <p>This parameter is required.</p>
         */
        public Builder conditionType(String conditionType) {
            this.putQueryParameter("ConditionType", conditionType);
            this.conditionType = conditionType;
            return this;
        }

        /**
         * FilterConditions.
         */
        public Builder filterConditions(String filterConditions) {
            this.putQueryParameter("FilterConditions", filterConditions);
            this.filterConditions = filterConditions;
            return this;
        }

        /**
         * Lang.
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * SourceIp.
         */
        public Builder sourceIp(String sourceIp) {
            this.putQueryParameter("SourceIp", sourceIp);
            this.sourceIp = sourceIp;
            return this;
        }

        @Override
        public DescribeSasLeftConditionRequest build() {
            return new DescribeSasLeftConditionRequest(this);
        } 

    } 

}
