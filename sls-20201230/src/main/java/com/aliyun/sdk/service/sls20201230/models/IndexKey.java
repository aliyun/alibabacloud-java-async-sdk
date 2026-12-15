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
 * {@link IndexKey} extends {@link TeaModel}
 *
 * <p>IndexKey</p>
 */
public class IndexKey extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("alias")
    private String alias;

    @com.aliyun.core.annotation.NameInMap("caseSensitive")
    private Boolean caseSensitive;

    @com.aliyun.core.annotation.NameInMap("chn")
    private Boolean chn;

    @com.aliyun.core.annotation.NameInMap("doc_value")
    private Boolean docValue;

    @com.aliyun.core.annotation.NameInMap("embedding")
    private String embedding;

    @com.aliyun.core.annotation.NameInMap("index_all")
    private Boolean indexAll;

    @com.aliyun.core.annotation.NameInMap("json_keys")
    private java.util.Map<String, IndexJsonKey> jsonKeys;

    @com.aliyun.core.annotation.NameInMap("max_depth")
    private Long maxDepth;

    @com.aliyun.core.annotation.NameInMap("token")
    private java.util.List<String> token;

    @com.aliyun.core.annotation.NameInMap("type")
    @com.aliyun.core.annotation.Validation(required = true)
    private String type;

    @com.aliyun.core.annotation.NameInMap("vector_index")
    private String vectorIndex;

    private IndexKey(Builder builder) {
        this.alias = builder.alias;
        this.caseSensitive = builder.caseSensitive;
        this.chn = builder.chn;
        this.docValue = builder.docValue;
        this.embedding = builder.embedding;
        this.indexAll = builder.indexAll;
        this.jsonKeys = builder.jsonKeys;
        this.maxDepth = builder.maxDepth;
        this.token = builder.token;
        this.type = builder.type;
        this.vectorIndex = builder.vectorIndex;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static IndexKey create() {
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
     * @return embedding
     */
    public String getEmbedding() {
        return this.embedding;
    }

    /**
     * @return indexAll
     */
    public Boolean getIndexAll() {
        return this.indexAll;
    }

    /**
     * @return jsonKeys
     */
    public java.util.Map<String, IndexJsonKey> getJsonKeys() {
        return this.jsonKeys;
    }

    /**
     * @return maxDepth
     */
    public Long getMaxDepth() {
        return this.maxDepth;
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

    /**
     * @return vectorIndex
     */
    public String getVectorIndex() {
        return this.vectorIndex;
    }

    public static final class Builder {
        private String alias; 
        private Boolean caseSensitive; 
        private Boolean chn; 
        private Boolean docValue; 
        private String embedding; 
        private Boolean indexAll; 
        private java.util.Map<String, IndexJsonKey> jsonKeys; 
        private Long maxDepth; 
        private java.util.List<String> token; 
        private String type; 
        private String vectorIndex; 

        private Builder() {
        } 

        private Builder(IndexKey model) {
            this.alias = model.alias;
            this.caseSensitive = model.caseSensitive;
            this.chn = model.chn;
            this.docValue = model.docValue;
            this.embedding = model.embedding;
            this.indexAll = model.indexAll;
            this.jsonKeys = model.jsonKeys;
            this.maxDepth = model.maxDepth;
            this.token = model.token;
            this.type = model.type;
            this.vectorIndex = model.vectorIndex;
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
         * <p>Specifies whether the field is case-sensitive.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder caseSensitive(Boolean caseSensitive) {
            this.caseSensitive = caseSensitive;
            return this;
        }

        /**
         * <p>Specifies whether the field contains Chinese characters.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder chn(Boolean chn) {
            this.chn = chn;
            return this;
        }

        /**
         * <p>Specifies whether statistics collection is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder docValue(Boolean docValue) {
            this.docValue = docValue;
            return this;
        }

        /**
         * <p>The name of the embedding model used.</p>
         * 
         * <strong>example:</strong>
         * <p>sls-multilang-v3</p>
         */
        public Builder embedding(String embedding) {
            this.embedding = embedding;
            return this;
        }

        /**
         * <p>Specifies whether auto index is enabled for all text fields in the JSON object.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder indexAll(Boolean indexAll) {
            this.indexAll = indexAll;
            return this;
        }

        /**
         * <p>json key</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *     &quot;sub_field1&quot;: {
         *         &quot;alias&quot;: &quot;&quot;,
         *         &quot;caseSensitive&quot;: false,
         *         &quot;chn&quot;: false,
         *         &quot;doc_value&quot;: true,
         *         &quot;token&quot;: [&quot;,&quot;, &quot; &quot;, &quot;&quot;&quot;, &quot;&quot;&quot;],
         *         &quot;type&quot;: &quot;text&quot;
         *     },
         *     &quot;sub_field2&quot;: {
         *         &quot;alias&quot;: &quot;&quot;,
         *         &quot;doc_value&quot;: true,
         *         &quot;type&quot;: &quot;long&quot;
         *     }
         * }</p>
         */
        public Builder jsonKeys(java.util.Map<String, IndexJsonKey> jsonKeys) {
            this.jsonKeys = jsonKeys;
            return this;
        }

        /**
         * <p>The maximum depth.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder maxDepth(Long maxDepth) {
            this.maxDepth = maxDepth;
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

        /**
         * <p>The vector index configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>high_recall</p>
         */
        public Builder vectorIndex(String vectorIndex) {
            this.vectorIndex = vectorIndex;
            return this;
        }

        public IndexKey build() {
            return new IndexKey(this);
        } 

    } 

}
