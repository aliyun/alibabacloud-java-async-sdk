// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link IndexJsonKey} extends {@link TeaModel}
 *
 * <p>IndexJsonKey</p>
 */
public class IndexJsonKey extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("alias")
    private String alias;

    @com.aliyun.core.annotation.NameInMap("caseSensitive")
    private Boolean caseSensitive;

    @com.aliyun.core.annotation.NameInMap("chn")
    private Boolean chn;

    @com.aliyun.core.annotation.NameInMap("doc_value")
    private Boolean docValue;

    @com.aliyun.core.annotation.NameInMap("token")
    private java.util.List<String> token;

    @com.aliyun.core.annotation.NameInMap("type")
    @com.aliyun.core.annotation.Validation(required = true)
    private String type;

    private IndexJsonKey(Builder builder) {
        this.alias = builder.alias;
        this.caseSensitive = builder.caseSensitive;
        this.chn = builder.chn;
        this.docValue = builder.docValue;
        this.token = builder.token;
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static IndexJsonKey create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return alias
     */
    public String getAlias() {
        return this.alias;
    }

    /**
     * @return caseSensitive
     */
    public Boolean getCaseSensitive() {
        return this.caseSensitive;
    }

    /**
     * @return chn
     */
    public Boolean getChn() {
        return this.chn;
    }

    /**
     * @return docValue
     */
    public Boolean getDocValue() {
        return this.docValue;
    }

    /**
     * @return token
     */
    public java.util.List<String> getToken() {
        return this.token;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    public static final class Builder {
        private String alias; 
        private Boolean caseSensitive; 
        private Boolean chn; 
        private Boolean docValue; 
        private java.util.List<String> token; 
        private String type; 

        private Builder() {
        } 

        private Builder(IndexJsonKey model) {
            this.alias = model.alias;
            this.caseSensitive = model.caseSensitive;
            this.chn = model.chn;
            this.docValue = model.docValue;
            this.token = model.token;
            this.type = model.type;
        } 

        /**
         * <p>The alias.</p>
         * 
         * <strong>example:</strong>
         * <p>myAlias</p>
         */
        public Builder alias(String alias) {
            this.alias = alias;
            return this;
        }

        /**
         * <p>The case sensitivity.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder caseSensitive(Boolean caseSensitive) {
            this.caseSensitive = caseSensitive;
            return this;
        }

        /**
         * <p>The inclusion of Chinese characters.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder chn(Boolean chn) {
            this.chn = chn;
            return this;
        }

        /**
         * <p>The statistics collection.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder docValue(Boolean docValue) {
            this.docValue = docValue;
            return this;
        }

        /**
         * <p>The delimiter.</p>
         */
        public Builder token(java.util.List<String> token) {
            this.token = token;
            return this;
        }

        /**
         * <p>The field type.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>text</p>
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        public IndexJsonKey build() {
            return new IndexJsonKey(this);
        } 

    } 

}
