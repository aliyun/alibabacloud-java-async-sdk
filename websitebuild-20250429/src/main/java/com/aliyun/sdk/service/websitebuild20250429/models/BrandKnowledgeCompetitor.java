// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.websitebuild20250429.models;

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
 * {@link BrandKnowledgeCompetitor} extends {@link TeaModel}
 *
 * <p>BrandKnowledgeCompetitor</p>
 */
public class BrandKnowledgeCompetitor extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("IdentifierList")
    private java.util.List<String> identifierList;

    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("Url")
    private String url;

    private BrandKnowledgeCompetitor(Builder builder) {
        this.identifierList = builder.identifierList;
        this.name = builder.name;
        this.url = builder.url;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static BrandKnowledgeCompetitor create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return identifierList
     */
    public java.util.List<String> getIdentifierList() {
        return this.identifierList;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return url
     */
    public String getUrl() {
        return this.url;
    }

    public static final class Builder {
        private java.util.List<String> identifierList; 
        private String name; 
        private String url; 

        private Builder() {
        } 

        private Builder(BrandKnowledgeCompetitor model) {
            this.identifierList = model.identifierList;
            this.name = model.name;
            this.url = model.url;
        } 

        /**
         * <p>The competitor aliases.</p>
         */
        public Builder identifierList(java.util.List<String> identifierList) {
            this.identifierList = identifierList;
            return this;
        }

        /**
         * <p>The competitor name.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample collaboration</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The competitor official website.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com">https://example.com</a></p>
         */
        public Builder url(String url) {
            this.url = url;
            return this;
        }

        public BrandKnowledgeCompetitor build() {
            return new BrandKnowledgeCompetitor(this);
        } 

    } 

}
