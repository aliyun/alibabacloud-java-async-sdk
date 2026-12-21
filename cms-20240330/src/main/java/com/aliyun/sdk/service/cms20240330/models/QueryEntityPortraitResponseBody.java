// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link QueryEntityPortraitResponseBody} extends {@link TeaModel}
 *
 * <p>QueryEntityPortraitResponseBody</p>
 */
public class QueryEntityPortraitResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("items")
    private java.util.List<Items> items;

    @com.aliyun.core.annotation.NameInMap("rawChunks")
    private java.util.Map<String, ?> rawChunks;

    @com.aliyun.core.annotation.NameInMap("sourceFacts")
    private java.util.Map<String, ?> sourceFacts;

    @com.aliyun.core.annotation.NameInMap("workspace")
    private String workspace;

    private QueryEntityPortraitResponseBody(Builder builder) {
        this.items = builder.items;
        this.rawChunks = builder.rawChunks;
        this.sourceFacts = builder.sourceFacts;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QueryEntityPortraitResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return items
     */
    public java.util.List<Items> getItems() {
        return this.items;
    }

    /**
     * @return rawChunks
     */
    public java.util.Map<String, ?> getRawChunks() {
        return this.rawChunks;
    }

    /**
     * @return sourceFacts
     */
    public java.util.Map<String, ?> getSourceFacts() {
        return this.sourceFacts;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder {
        private java.util.List<Items> items; 
        private java.util.Map<String, ?> rawChunks; 
        private java.util.Map<String, ?> sourceFacts; 
        private String workspace; 

        private Builder() {
        } 

        private Builder(QueryEntityPortraitResponseBody model) {
            this.items = model.items;
            this.rawChunks = model.rawChunks;
            this.sourceFacts = model.sourceFacts;
            this.workspace = model.workspace;
        } 

        /**
         * <p>The evidence.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;id&quot;:&quot;mem_01&quot;,&quot;text&quot;:&quot;The node pool uses pay-as-you-go elastic nodes.&quot;,&quot;factType&quot;:&quot;world&quot;,&quot;timestamp&quot;:&quot;2026-12-01T06:00:00Z&quot;,&quot;tags&quot;:[&quot;infrastructure&quot;],&quot;entities&quot;:[&quot;nodepool&quot;]}]</p>
         */
        public Builder items(java.util.List<Items> items) {
            this.items = items;
            return this;
        }

        /**
         * <p>The raw evidence chunks. This field is empty if needRawEvidence is set to false.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        public Builder rawChunks(java.util.Map<String, ?> rawChunks) {
            this.rawChunks = rawChunks;
            return this;
        }

        /**
         * <p>The source facts corresponding to the evidence.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;mem_01&quot;:{&quot;text&quot;:&quot;The node pool uses pay-as-you-go elastic nodes.&quot;}}</p>
         */
        public Builder sourceFacts(java.util.Map<String, ?> sourceFacts) {
            this.sourceFacts = sourceFacts;
            return this;
        }

        /**
         * <p>The workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>prod-cn-beijing</p>
         */
        public Builder workspace(String workspace) {
            this.workspace = workspace;
            return this;
        }

        public QueryEntityPortraitResponseBody build() {
            return new QueryEntityPortraitResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link QueryEntityPortraitResponseBody} extends {@link TeaModel}
     *
     * <p>QueryEntityPortraitResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("entities")
        private java.util.List<String> entities;

        @com.aliyun.core.annotation.NameInMap("factType")
        private String factType;

        @com.aliyun.core.annotation.NameInMap("id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("tags")
        private java.util.List<String> tags;

        @com.aliyun.core.annotation.NameInMap("text")
        private String text;

        @com.aliyun.core.annotation.NameInMap("timestamp")
        private String timestamp;

        private Items(Builder builder) {
            this.entities = builder.entities;
            this.factType = builder.factType;
            this.id = builder.id;
            this.tags = builder.tags;
            this.text = builder.text;
            this.timestamp = builder.timestamp;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return entities
         */
        public java.util.List<String> getEntities() {
            return this.entities;
        }

        /**
         * @return factType
         */
        public String getFactType() {
            return this.factType;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return tags
         */
        public java.util.List<String> getTags() {
            return this.tags;
        }

        /**
         * @return text
         */
        public String getText() {
            return this.text;
        }

        /**
         * @return timestamp
         */
        public String getTimestamp() {
            return this.timestamp;
        }

        public static final class Builder {
            private java.util.List<String> entities; 
            private String factType; 
            private String id; 
            private java.util.List<String> tags; 
            private String text; 
            private String timestamp; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.entities = model.entities;
                this.factType = model.factType;
                this.id = model.id;
                this.tags = model.tags;
                this.text = model.text;
                this.timestamp = model.timestamp;
            } 

            /**
             * <p>The related entities.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;nodepool&quot;]</p>
             */
            public Builder entities(java.util.List<String> entities) {
                this.entities = entities;
                return this;
            }

            /**
             * <p>The fact type. This value is null if the evidence has no type.</p>
             * 
             * <strong>example:</strong>
             * <p>world</p>
             */
            public Builder factType(String factType) {
                this.factType = factType;
                return this;
            }

            /**
             * <p>The evidence ID.</p>
             * 
             * <strong>example:</strong>
             * <p>mem_01</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The tags.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;infrastructure&quot;]</p>
             */
            public Builder tags(java.util.List<String> tags) {
                this.tags = tags;
                return this;
            }

            /**
             * <p>The evidence text.</p>
             * 
             * <strong>example:</strong>
             * <p>The node pool uses pay-as-you-go elastic nodes</p>
             */
            public Builder text(String text) {
                this.text = text;
                return this;
            }

            /**
             * <p>The fact time in ISO 8601 UTC format (YYYY-MM-DDTHH:mm:ssZ). This value is null if the evidence has no time.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-01T06:00:00Z</p>
             */
            public Builder timestamp(String timestamp) {
                this.timestamp = timestamp;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
}
