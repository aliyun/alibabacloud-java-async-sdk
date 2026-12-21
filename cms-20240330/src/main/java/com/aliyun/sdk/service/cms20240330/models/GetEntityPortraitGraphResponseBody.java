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
 * {@link GetEntityPortraitGraphResponseBody} extends {@link TeaModel}
 *
 * <p>GetEntityPortraitGraphResponseBody</p>
 */
public class GetEntityPortraitGraphResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("edges")
    private java.util.List<Edges> edges;

    @com.aliyun.core.annotation.NameInMap("limit")
    private Integer limit;

    @com.aliyun.core.annotation.NameInMap("nodes")
    private java.util.List<Nodes> nodes;

    @com.aliyun.core.annotation.NameInMap("total")
    private Integer total;

    @com.aliyun.core.annotation.NameInMap("workspace")
    private String workspace;

    private GetEntityPortraitGraphResponseBody(Builder builder) {
        this.edges = builder.edges;
        this.limit = builder.limit;
        this.nodes = builder.nodes;
        this.total = builder.total;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetEntityPortraitGraphResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return edges
     */
    public java.util.List<Edges> getEdges() {
        return this.edges;
    }

    /**
     * @return limit
     */
    public Integer getLimit() {
        return this.limit;
    }

    /**
     * @return nodes
     */
    public java.util.List<Nodes> getNodes() {
        return this.nodes;
    }

    /**
     * @return total
     */
    public Integer getTotal() {
        return this.total;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder {
        private java.util.List<Edges> edges; 
        private Integer limit; 
        private java.util.List<Nodes> nodes; 
        private Integer total; 
        private String workspace; 

        private Builder() {
        } 

        private Builder(GetEntityPortraitGraphResponseBody model) {
            this.edges = model.edges;
            this.limit = model.limit;
            this.nodes = model.nodes;
            this.total = model.total;
            this.workspace = model.workspace;
        } 

        /**
         * <p>The edges between facts. These edges connect only the nodes returned in the current request.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;id&quot;:&quot;edge_01&quot;,&quot;source&quot;:&quot;mem_01&quot;,&quot;target&quot;:&quot;mem_02&quot;,&quot;linkType&quot;:&quot;semantic&quot;,&quot;weight&quot;:0.8,&quot;entityName&quot;:&quot;nodepool&quot;}]</p>
         */
        public Builder edges(java.util.List<Edges> edges) {
            this.edges = edges;
            return this;
        }

        /**
         * <p>The actual maximum number of nodes returned in the current request.</p>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        public Builder limit(Integer limit) {
            this.limit = limit;
            return this;
        }

        /**
         * <p>The fact nodes.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;id&quot;:&quot;mem_01&quot;,&quot;label&quot;:&quot;world&quot;,&quot;text&quot;:&quot;The node pool uses pay-as-you-go elastic nodes.&quot;,&quot;factType&quot;:&quot;world&quot;,&quot;context&quot;:&quot;The node pool uses pay-as-you-go elastic nodes.&quot;,&quot;entities&quot;:&quot;nodepool&quot;,&quot;tags&quot;:[&quot;infrastructure&quot;],&quot;occurredStart&quot;:&quot;2026-12-01T06:00:00Z&quot;,&quot;mentionedAt&quot;:&quot;2026-12-01T06:00:00Z&quot;}]</p>
         */
        public Builder nodes(java.util.List<Nodes> nodes) {
            this.nodes = nodes;
            return this;
        }

        /**
         * <p>The total number of facts that match the filter conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        public Builder total(Integer total) {
            this.total = total;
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

        public GetEntityPortraitGraphResponseBody build() {
            return new GetEntityPortraitGraphResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetEntityPortraitGraphResponseBody} extends {@link TeaModel}
     *
     * <p>GetEntityPortraitGraphResponseBody</p>
     */
    public static class Edges extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("entityName")
        private String entityName;

        @com.aliyun.core.annotation.NameInMap("id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("linkType")
        private String linkType;

        @com.aliyun.core.annotation.NameInMap("source")
        private String source;

        @com.aliyun.core.annotation.NameInMap("target")
        private String target;

        @com.aliyun.core.annotation.NameInMap("weight")
        private Double weight;

        private Edges(Builder builder) {
            this.entityName = builder.entityName;
            this.id = builder.id;
            this.linkType = builder.linkType;
            this.source = builder.source;
            this.target = builder.target;
            this.weight = builder.weight;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Edges create() {
            return builder().build();
        }

        /**
         * @return entityName
         */
        public String getEntityName() {
            return this.entityName;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return linkType
         */
        public String getLinkType() {
            return this.linkType;
        }

        /**
         * @return source
         */
        public String getSource() {
            return this.source;
        }

        /**
         * @return target
         */
        public String getTarget() {
            return this.target;
        }

        /**
         * @return weight
         */
        public Double getWeight() {
            return this.weight;
        }

        public static final class Builder {
            private String entityName; 
            private String id; 
            private String linkType; 
            private String source; 
            private String target; 
            private Double weight; 

            private Builder() {
            } 

            private Builder(Edges model) {
                this.entityName = model.entityName;
                this.id = model.id;
                this.linkType = model.linkType;
                this.source = model.source;
                this.target = model.target;
                this.weight = model.weight;
            } 

            /**
             * <p>The name of the entity on the relationship.</p>
             * 
             * <strong>example:</strong>
             * <p>nodepool</p>
             */
            public Builder entityName(String entityName) {
                this.entityName = entityName;
                return this;
            }

            /**
             * <p>The edge ID.</p>
             * 
             * <strong>example:</strong>
             * <p>edge_01</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The relationship type.</p>
             * 
             * <strong>example:</strong>
             * <p>semantic</p>
             */
            public Builder linkType(String linkType) {
                this.linkType = linkType;
                return this;
            }

            /**
             * <p>The source node.</p>
             * 
             * <strong>example:</strong>
             * <p>mem_01</p>
             */
            public Builder source(String source) {
                this.source = source;
                return this;
            }

            /**
             * <p>The target node.</p>
             * 
             * <strong>example:</strong>
             * <p>mem_02</p>
             */
            public Builder target(String target) {
                this.target = target;
                return this;
            }

            /**
             * <p>The relationship weight.</p>
             * 
             * <strong>example:</strong>
             * <p>0.8</p>
             */
            public Builder weight(Double weight) {
                this.weight = weight;
                return this;
            }

            public Edges build() {
                return new Edges(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetEntityPortraitGraphResponseBody} extends {@link TeaModel}
     *
     * <p>GetEntityPortraitGraphResponseBody</p>
     */
    public static class Nodes extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("context")
        private String context;

        @com.aliyun.core.annotation.NameInMap("createdAt")
        private String createdAt;

        @com.aliyun.core.annotation.NameInMap("entities")
        private String entities;

        @com.aliyun.core.annotation.NameInMap("eventDate")
        private String eventDate;

        @com.aliyun.core.annotation.NameInMap("factType")
        private String factType;

        @com.aliyun.core.annotation.NameInMap("id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("label")
        private String label;

        @com.aliyun.core.annotation.NameInMap("mentionedAt")
        private String mentionedAt;

        @com.aliyun.core.annotation.NameInMap("occurredEnd")
        private String occurredEnd;

        @com.aliyun.core.annotation.NameInMap("occurredStart")
        private String occurredStart;

        @com.aliyun.core.annotation.NameInMap("tags")
        private java.util.List<String> tags;

        @com.aliyun.core.annotation.NameInMap("text")
        private String text;

        private Nodes(Builder builder) {
            this.context = builder.context;
            this.createdAt = builder.createdAt;
            this.entities = builder.entities;
            this.eventDate = builder.eventDate;
            this.factType = builder.factType;
            this.id = builder.id;
            this.label = builder.label;
            this.mentionedAt = builder.mentionedAt;
            this.occurredEnd = builder.occurredEnd;
            this.occurredStart = builder.occurredStart;
            this.tags = builder.tags;
            this.text = builder.text;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Nodes create() {
            return builder().build();
        }

        /**
         * @return context
         */
        public String getContext() {
            return this.context;
        }

        /**
         * @return createdAt
         */
        public String getCreatedAt() {
            return this.createdAt;
        }

        /**
         * @return entities
         */
        public String getEntities() {
            return this.entities;
        }

        /**
         * @return eventDate
         */
        public String getEventDate() {
            return this.eventDate;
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
         * @return label
         */
        public String getLabel() {
            return this.label;
        }

        /**
         * @return mentionedAt
         */
        public String getMentionedAt() {
            return this.mentionedAt;
        }

        /**
         * @return occurredEnd
         */
        public String getOccurredEnd() {
            return this.occurredEnd;
        }

        /**
         * @return occurredStart
         */
        public String getOccurredStart() {
            return this.occurredStart;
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

        public static final class Builder {
            private String context; 
            private String createdAt; 
            private String entities; 
            private String eventDate; 
            private String factType; 
            private String id; 
            private String label; 
            private String mentionedAt; 
            private String occurredEnd; 
            private String occurredStart; 
            private java.util.List<String> tags; 
            private String text; 

            private Builder() {
            } 

            private Builder(Nodes model) {
                this.context = model.context;
                this.createdAt = model.createdAt;
                this.entities = model.entities;
                this.eventDate = model.eventDate;
                this.factType = model.factType;
                this.id = model.id;
                this.label = model.label;
                this.mentionedAt = model.mentionedAt;
                this.occurredEnd = model.occurredEnd;
                this.occurredStart = model.occurredStart;
                this.tags = model.tags;
                this.text = model.text;
            } 

            /**
             * <p>The context.</p>
             * 
             * <strong>example:</strong>
             * <p>The node pool uses pay-as-you-go elastic nodes</p>
             */
            public Builder context(String context) {
                this.context = context;
                return this;
            }

            /**
             * <p>The time when the fact was written in the ISO 8601 UTC format (YYYY-MM-DDTHH:mm:ssZ). This value is null if the write time is not available.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-01T06:00:00Z</p>
             */
            public Builder createdAt(String createdAt) {
                this.createdAt = createdAt;
                return this;
            }

            /**
             * <p>The entities.</p>
             * 
             * <strong>example:</strong>
             * <p>nodepool</p>
             */
            public Builder entities(String entities) {
                this.entities = entities;
                return this;
            }

            /**
             * <p>The event date of the fact in the YYYY-MM-DD HH:mm format. This value is null if the event date is not available.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-01 06:00</p>
             */
            public Builder eventDate(String eventDate) {
                this.eventDate = eventDate;
                return this;
            }

            /**
             * <p>The fact type. This value is null if the node does not have a type.</p>
             * 
             * <strong>example:</strong>
             * <p>world</p>
             */
            public Builder factType(String factType) {
                this.factType = factType;
                return this;
            }

            /**
             * <p>The node ID.</p>
             * 
             * <strong>example:</strong>
             * <p>mem_01</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The node label.</p>
             * 
             * <strong>example:</strong>
             * <p>world</p>
             */
            public Builder label(String label) {
                this.label = label;
                return this;
            }

            /**
             * <p>The time when the fact was mentioned. This value is null if the mention time is not available.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-01T06:00:00Z</p>
             */
            public Builder mentionedAt(String mentionedAt) {
                this.mentionedAt = mentionedAt;
                return this;
            }

            /**
             * <p>The time when the fact occurrence ended. This value is null if the end time is not available.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-01T08:00:00Z</p>
             */
            public Builder occurredEnd(String occurredEnd) {
                this.occurredEnd = occurredEnd;
                return this;
            }

            /**
             * <p>The time when the fact occurred. This value is null if the occurrence time is not available.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-01T06:00:00Z</p>
             */
            public Builder occurredStart(String occurredStart) {
                this.occurredStart = occurredStart;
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
             * <p>The fact text.</p>
             * 
             * <strong>example:</strong>
             * <p>The node pool uses pay-as-you-go elastic nodes</p>
             */
            public Builder text(String text) {
                this.text = text;
                return this;
            }

            public Nodes build() {
                return new Nodes(this);
            } 

        } 

    }
}
