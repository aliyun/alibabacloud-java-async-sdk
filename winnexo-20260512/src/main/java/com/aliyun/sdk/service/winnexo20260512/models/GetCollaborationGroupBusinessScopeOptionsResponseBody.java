// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.winnexo20260512.models;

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
 * {@link GetCollaborationGroupBusinessScopeOptionsResponseBody} extends {@link TeaModel}
 *
 * <p>GetCollaborationGroupBusinessScopeOptionsResponseBody</p>
 */
public class GetCollaborationGroupBusinessScopeOptionsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("attributeOptions")
    private java.util.List<AttributeOptions> attributeOptions;

    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("directAnalysisViews")
    private java.util.List<DirectAnalysisViews> directAnalysisViews;

    @com.aliyun.core.annotation.NameInMap("directRelations")
    private java.util.List<DirectRelations> directRelations;

    @com.aliyun.core.annotation.NameInMap("graphs")
    private java.util.List<Graphs> graphs;

    @com.aliyun.core.annotation.NameInMap("indirectRelations")
    private java.util.List<IndirectRelations> indirectRelations;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("objectTypes")
    private java.util.List<ObjectTypes> objectTypes;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private GetCollaborationGroupBusinessScopeOptionsResponseBody(Builder builder) {
        this.attributeOptions = builder.attributeOptions;
        this.code = builder.code;
        this.directAnalysisViews = builder.directAnalysisViews;
        this.directRelations = builder.directRelations;
        this.graphs = builder.graphs;
        this.indirectRelations = builder.indirectRelations;
        this.message = builder.message;
        this.objectTypes = builder.objectTypes;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetCollaborationGroupBusinessScopeOptionsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return attributeOptions
     */
    public java.util.List<AttributeOptions> getAttributeOptions() {
        return this.attributeOptions;
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return directAnalysisViews
     */
    public java.util.List<DirectAnalysisViews> getDirectAnalysisViews() {
        return this.directAnalysisViews;
    }

    /**
     * @return directRelations
     */
    public java.util.List<DirectRelations> getDirectRelations() {
        return this.directRelations;
    }

    /**
     * @return graphs
     */
    public java.util.List<Graphs> getGraphs() {
        return this.graphs;
    }

    /**
     * @return indirectRelations
     */
    public java.util.List<IndirectRelations> getIndirectRelations() {
        return this.indirectRelations;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return objectTypes
     */
    public java.util.List<ObjectTypes> getObjectTypes() {
        return this.objectTypes;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<AttributeOptions> attributeOptions; 
        private String code; 
        private java.util.List<DirectAnalysisViews> directAnalysisViews; 
        private java.util.List<DirectRelations> directRelations; 
        private java.util.List<Graphs> graphs; 
        private java.util.List<IndirectRelations> indirectRelations; 
        private String message; 
        private java.util.List<ObjectTypes> objectTypes; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetCollaborationGroupBusinessScopeOptionsResponseBody model) {
            this.attributeOptions = model.attributeOptions;
            this.code = model.code;
            this.directAnalysisViews = model.directAnalysisViews;
            this.directRelations = model.directRelations;
            this.graphs = model.graphs;
            this.indirectRelations = model.indirectRelations;
            this.message = model.message;
            this.objectTypes = model.objectTypes;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The attribute candidates for the core object, selected direct relations, two-hop relations, and analysis views.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;attributes&quot;:[{&quot;disabledReason&quot;:null,&quot;displayName&quot;:&quot;Name&quot;,&quot;name&quot;:&quot;name&quot;,&quot;readable&quot;:true}],&quot;forbiddenCount&quot;:0,&quot;selectedAttributeNames&quot;:[&quot;name&quot;],&quot;selectedCount&quot;:1,&quot;targetDisplayName&quot;:&quot;Opportunity&quot;,&quot;targetKind&quot;:&quot;object_type&quot;,&quot;targetName&quot;:&quot;opportunity&quot;,&quot;totalCount&quot;:10}]</p>
         */
        public Builder attributeOptions(java.util.List<AttributeOptions> attributeOptions) {
            this.attributeOptions = attributeOptions;
            return this;
        }

        /**
         * <p>The business execution status code. The value is 200 if the call is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The analysis view candidates directly related to the core object.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;analysisName&quot;:&quot;opportunity_summary&quot;,&quot;displayName&quot;:&quot;Opportunity Summary&quot;,&quot;relationPath&quot;:[&quot;summarized_by&quot;]}]</p>
         */
        public Builder directAnalysisViews(java.util.List<DirectAnalysisViews> directAnalysisViews) {
            this.directAnalysisViews = directAnalysisViews;
            return this;
        }

        /**
         * <p>The one-level direct relation candidates of the core object.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;displayName&quot;:&quot;Associated Customer&quot;,&quot;relationPath&quot;:[&quot;belongs_to&quot;],&quot;targetObjectType&quot;:&quot;account&quot;}]</p>
         */
        public Builder directRelations(java.util.List<DirectRelations> directRelations) {
            this.directRelations = directRelations;
            return this;
        }

        /**
         * <p>The graphs that can be configured by the current administrator.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;displayName&quot;:&quot;Sales Graph&quot;,&quot;graphName&quot;:&quot;sales_graph&quot;}]</p>
         */
        public Builder graphs(java.util.List<Graphs> graphs) {
            this.graphs = graphs;
            return this;
        }

        /**
         * <p>The two-hop candidates of the selected direct relations that can be further expanded.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;displayName&quot;:&quot;Customer Manager&quot;,&quot;relationPath&quot;:[&quot;belongs_to&quot;,&quot;managed_by&quot;],&quot;targetObjectType&quot;:&quot;customer&quot;,&quot;viaObjectType&quot;:&quot;account&quot;}]</p>
         */
        public Builder indirectRelations(java.util.List<IndirectRelations> indirectRelations) {
            this.indirectRelations = indirectRelations;
            return this;
        }

        /**
         * <p>The business result description. It contains the error message if the call fails.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The candidates that can be used as core object types.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;allDisabledReason&quot;:null,&quot;canSelectAll&quot;:true,&quot;displayName&quot;:&quot;Opportunity&quot;,&quot;name&quot;:&quot;opportunity&quot;}]</p>
         */
        public Builder objectTypes(java.util.List<ObjectTypes> objectTypes) {
            this.objectTypes = objectTypes;
            return this;
        }

        /**
         * <p>The tracking ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>019FF406-1B10-0065-A97D-2D1920C2A03D</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetCollaborationGroupBusinessScopeOptionsResponseBody build() {
            return new GetCollaborationGroupBusinessScopeOptionsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetCollaborationGroupBusinessScopeOptionsResponseBody} extends {@link TeaModel}
     *
     * <p>GetCollaborationGroupBusinessScopeOptionsResponseBody</p>
     */
    public static class Attributes extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("disabledReason")
        private String disabledReason;

        @com.aliyun.core.annotation.NameInMap("displayName")
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("readable")
        private Boolean readable;

        private Attributes(Builder builder) {
            this.disabledReason = builder.disabledReason;
            this.displayName = builder.displayName;
            this.name = builder.name;
            this.readable = builder.readable;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Attributes create() {
            return builder().build();
        }

        /**
         * @return disabledReason
         */
        public String getDisabledReason() {
            return this.disabledReason;
        }

        /**
         * @return displayName
         */
        public String getDisplayName() {
            return this.displayName;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return readable
         */
        public Boolean getReadable() {
            return this.readable;
        }

        public static final class Builder {
            private String disabledReason; 
            private String displayName; 
            private String name; 
            private Boolean readable; 

            private Builder() {
            } 

            private Builder(Attributes model) {
                this.disabledReason = model.disabledReason;
                this.displayName = model.displayName;
                this.name = model.name;
                this.readable = model.readable;
            } 

            /**
             * <p>The reason why the attribute cannot be selected. The value is null if the attribute is readable.</p>
             * 
             * <strong>example:</strong>
             * <p>NO_READ_PERMISSION</p>
             */
            public Builder disabledReason(String disabledReason) {
                this.disabledReason = disabledReason;
                return this;
            }

            /**
             * <p>The display name of the attribute.</p>
             * 
             * <strong>example:</strong>
             * <p>Name</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>The technical name of the attribute.</p>
             * 
             * <strong>example:</strong>
             * <p>name</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>Specifies whether the current administrator has read permissions on the attribute.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder readable(Boolean readable) {
                this.readable = readable;
                return this;
            }

            public Attributes build() {
                return new Attributes(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetCollaborationGroupBusinessScopeOptionsResponseBody} extends {@link TeaModel}
     *
     * <p>GetCollaborationGroupBusinessScopeOptionsResponseBody</p>
     */
    public static class AttributeOptions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("attributes")
        private java.util.List<Attributes> attributes;

        @com.aliyun.core.annotation.NameInMap("forbiddenCount")
        private Integer forbiddenCount;

        @com.aliyun.core.annotation.NameInMap("selectedAttributeNames")
        private java.util.List<String> selectedAttributeNames;

        @com.aliyun.core.annotation.NameInMap("selectedCount")
        private Integer selectedCount;

        @com.aliyun.core.annotation.NameInMap("targetDisplayName")
        private String targetDisplayName;

        @com.aliyun.core.annotation.NameInMap("targetKind")
        private String targetKind;

        @com.aliyun.core.annotation.NameInMap("targetName")
        private String targetName;

        @com.aliyun.core.annotation.NameInMap("totalCount")
        private Integer totalCount;

        private AttributeOptions(Builder builder) {
            this.attributes = builder.attributes;
            this.forbiddenCount = builder.forbiddenCount;
            this.selectedAttributeNames = builder.selectedAttributeNames;
            this.selectedCount = builder.selectedCount;
            this.targetDisplayName = builder.targetDisplayName;
            this.targetKind = builder.targetKind;
            this.targetName = builder.targetName;
            this.totalCount = builder.totalCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AttributeOptions create() {
            return builder().build();
        }

        /**
         * @return attributes
         */
        public java.util.List<Attributes> getAttributes() {
            return this.attributes;
        }

        /**
         * @return forbiddenCount
         */
        public Integer getForbiddenCount() {
            return this.forbiddenCount;
        }

        /**
         * @return selectedAttributeNames
         */
        public java.util.List<String> getSelectedAttributeNames() {
            return this.selectedAttributeNames;
        }

        /**
         * @return selectedCount
         */
        public Integer getSelectedCount() {
            return this.selectedCount;
        }

        /**
         * @return targetDisplayName
         */
        public String getTargetDisplayName() {
            return this.targetDisplayName;
        }

        /**
         * @return targetKind
         */
        public String getTargetKind() {
            return this.targetKind;
        }

        /**
         * @return targetName
         */
        public String getTargetName() {
            return this.targetName;
        }

        /**
         * @return totalCount
         */
        public Integer getTotalCount() {
            return this.totalCount;
        }

        public static final class Builder {
            private java.util.List<Attributes> attributes; 
            private Integer forbiddenCount; 
            private java.util.List<String> selectedAttributeNames; 
            private Integer selectedCount; 
            private String targetDisplayName; 
            private String targetKind; 
            private String targetName; 
            private Integer totalCount; 

            private Builder() {
            } 

            private Builder(AttributeOptions model) {
                this.attributes = model.attributes;
                this.forbiddenCount = model.forbiddenCount;
                this.selectedAttributeNames = model.selectedAttributeNames;
                this.selectedCount = model.selectedCount;
                this.targetDisplayName = model.targetDisplayName;
                this.targetKind = model.targetKind;
                this.targetName = model.targetName;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The attribute candidates for the target.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;disabledReason&quot;:null,&quot;displayName&quot;:&quot;Name&quot;,&quot;name&quot;:&quot;name&quot;,&quot;readable&quot;:true}]</p>
             */
            public Builder attributes(java.util.List<Attributes> attributes) {
                this.attributes = attributes;
                return this;
            }

            /**
             * <p>The number of attributes for which you do not have read permissions.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder forbiddenCount(Integer forbiddenCount) {
                this.forbiddenCount = forbiddenCount;
                return this;
            }

            /**
             * <p>The default selected attributes. If a configuration is saved, this is the whitelist. If no configuration is saved, this includes all readable attributes.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;name&quot;,&quot;stage&quot;]</p>
             */
            public Builder selectedAttributeNames(java.util.List<String> selectedAttributeNames) {
                this.selectedAttributeNames = selectedAttributeNames;
                return this;
            }

            /**
             * <p>The number of selected attributes.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder selectedCount(Integer selectedCount) {
                this.selectedCount = selectedCount;
                return this;
            }

            /**
             * <p>The display name of the target.</p>
             * 
             * <strong>example:</strong>
             * <p>Opportunity</p>
             */
            public Builder targetDisplayName(String targetDisplayName) {
                this.targetDisplayName = targetDisplayName;
                return this;
            }

            /**
             * <p>The target type. Valid values: object_type and analysis.</p>
             * 
             * <strong>example:</strong>
             * <p>object_type</p>
             */
            public Builder targetKind(String targetKind) {
                this.targetKind = targetKind;
                return this;
            }

            /**
             * <p>The technical name of the target.</p>
             * 
             * <strong>example:</strong>
             * <p>opportunity</p>
             */
            public Builder targetName(String targetName) {
                this.targetName = targetName;
                return this;
            }

            /**
             * <p>The total number of attributes.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder totalCount(Integer totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            public AttributeOptions build() {
                return new AttributeOptions(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetCollaborationGroupBusinessScopeOptionsResponseBody} extends {@link TeaModel}
     *
     * <p>GetCollaborationGroupBusinessScopeOptionsResponseBody</p>
     */
    public static class DirectAnalysisViews extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("analysisName")
        private String analysisName;

        @com.aliyun.core.annotation.NameInMap("displayName")
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("relationPath")
        private java.util.List<String> relationPath;

        private DirectAnalysisViews(Builder builder) {
            this.analysisName = builder.analysisName;
            this.displayName = builder.displayName;
            this.relationPath = builder.relationPath;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DirectAnalysisViews create() {
            return builder().build();
        }

        /**
         * @return analysisName
         */
        public String getAnalysisName() {
            return this.analysisName;
        }

        /**
         * @return displayName
         */
        public String getDisplayName() {
            return this.displayName;
        }

        /**
         * @return relationPath
         */
        public java.util.List<String> getRelationPath() {
            return this.relationPath;
        }

        public static final class Builder {
            private String analysisName; 
            private String displayName; 
            private java.util.List<String> relationPath; 

            private Builder() {
            } 

            private Builder(DirectAnalysisViews model) {
                this.analysisName = model.analysisName;
                this.displayName = model.displayName;
                this.relationPath = model.relationPath;
            } 

            /**
             * <p>The technical name of the analysis view.</p>
             * 
             * <strong>example:</strong>
             * <p>opportunity_summary</p>
             */
            public Builder analysisName(String analysisName) {
                this.analysisName = analysisName;
                return this;
            }

            /**
             * <p>The display name of the analysis view.</p>
             * 
             * <strong>example:</strong>
             * <p>Opportunity Summary</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>The technical name path of the relation from the core object to the analysis view.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;summarized_by&quot;]</p>
             */
            public Builder relationPath(java.util.List<String> relationPath) {
                this.relationPath = relationPath;
                return this;
            }

            public DirectAnalysisViews build() {
                return new DirectAnalysisViews(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetCollaborationGroupBusinessScopeOptionsResponseBody} extends {@link TeaModel}
     *
     * <p>GetCollaborationGroupBusinessScopeOptionsResponseBody</p>
     */
    public static class DirectRelations extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("displayName")
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("relationPath")
        private java.util.List<String> relationPath;

        @com.aliyun.core.annotation.NameInMap("targetObjectType")
        private String targetObjectType;

        private DirectRelations(Builder builder) {
            this.displayName = builder.displayName;
            this.relationPath = builder.relationPath;
            this.targetObjectType = builder.targetObjectType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DirectRelations create() {
            return builder().build();
        }

        /**
         * @return displayName
         */
        public String getDisplayName() {
            return this.displayName;
        }

        /**
         * @return relationPath
         */
        public java.util.List<String> getRelationPath() {
            return this.relationPath;
        }

        /**
         * @return targetObjectType
         */
        public String getTargetObjectType() {
            return this.targetObjectType;
        }

        public static final class Builder {
            private String displayName; 
            private java.util.List<String> relationPath; 
            private String targetObjectType; 

            private Builder() {
            } 

            private Builder(DirectRelations model) {
                this.displayName = model.displayName;
                this.relationPath = model.relationPath;
                this.targetObjectType = model.targetObjectType;
            } 

            /**
             * <p>The display name of the relation.</p>
             * 
             * <strong>example:</strong>
             * <p>Associated Customer</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>The technical name path of the one-hop relation starting from the core object.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;belongs_to&quot;]</p>
             */
            public Builder relationPath(java.util.List<String> relationPath) {
                this.relationPath = relationPath;
                return this;
            }

            /**
             * <p>The technical name of the related object type.</p>
             * 
             * <strong>example:</strong>
             * <p>account</p>
             */
            public Builder targetObjectType(String targetObjectType) {
                this.targetObjectType = targetObjectType;
                return this;
            }

            public DirectRelations build() {
                return new DirectRelations(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetCollaborationGroupBusinessScopeOptionsResponseBody} extends {@link TeaModel}
     *
     * <p>GetCollaborationGroupBusinessScopeOptionsResponseBody</p>
     */
    public static class Graphs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("displayName")
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("graphName")
        private String graphName;

        private Graphs(Builder builder) {
            this.displayName = builder.displayName;
            this.graphName = builder.graphName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Graphs create() {
            return builder().build();
        }

        /**
         * @return displayName
         */
        public String getDisplayName() {
            return this.displayName;
        }

        /**
         * @return graphName
         */
        public String getGraphName() {
            return this.graphName;
        }

        public static final class Builder {
            private String displayName; 
            private String graphName; 

            private Builder() {
            } 

            private Builder(Graphs model) {
                this.displayName = model.displayName;
                this.graphName = model.graphName;
            } 

            /**
             * <p>The display name of the graph.</p>
             * 
             * <strong>example:</strong>
             * <p>Sales Graph</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>The technical name of the graph.</p>
             * 
             * <strong>example:</strong>
             * <p>sales_graph</p>
             */
            public Builder graphName(String graphName) {
                this.graphName = graphName;
                return this;
            }

            public Graphs build() {
                return new Graphs(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetCollaborationGroupBusinessScopeOptionsResponseBody} extends {@link TeaModel}
     *
     * <p>GetCollaborationGroupBusinessScopeOptionsResponseBody</p>
     */
    public static class IndirectRelations extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("displayName")
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("relationPath")
        private java.util.List<String> relationPath;

        @com.aliyun.core.annotation.NameInMap("targetObjectType")
        private String targetObjectType;

        @com.aliyun.core.annotation.NameInMap("viaObjectType")
        private String viaObjectType;

        private IndirectRelations(Builder builder) {
            this.displayName = builder.displayName;
            this.relationPath = builder.relationPath;
            this.targetObjectType = builder.targetObjectType;
            this.viaObjectType = builder.viaObjectType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static IndirectRelations create() {
            return builder().build();
        }

        /**
         * @return displayName
         */
        public String getDisplayName() {
            return this.displayName;
        }

        /**
         * @return relationPath
         */
        public java.util.List<String> getRelationPath() {
            return this.relationPath;
        }

        /**
         * @return targetObjectType
         */
        public String getTargetObjectType() {
            return this.targetObjectType;
        }

        /**
         * @return viaObjectType
         */
        public String getViaObjectType() {
            return this.viaObjectType;
        }

        public static final class Builder {
            private String displayName; 
            private java.util.List<String> relationPath; 
            private String targetObjectType; 
            private String viaObjectType; 

            private Builder() {
            } 

            private Builder(IndirectRelations model) {
                this.displayName = model.displayName;
                this.relationPath = model.relationPath;
                this.targetObjectType = model.targetObjectType;
                this.viaObjectType = model.viaObjectType;
            } 

            /**
             * <p>The display name of the relation.</p>
             * 
             * <strong>example:</strong>
             * <p>Customer Manager</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>The technical name path of the two-hop relation starting from the core object.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;belongs_to&quot;,&quot;managed_by&quot;]</p>
             */
            public Builder relationPath(java.util.List<String> relationPath) {
                this.relationPath = relationPath;
                return this;
            }

            /**
             * <p>The technical name of the related object type.</p>
             * 
             * <strong>example:</strong>
             * <p>customer</p>
             */
            public Builder targetObjectType(String targetObjectType) {
                this.targetObjectType = targetObjectType;
                return this;
            }

            /**
             * <p>The selected direct relation object type that the two-hop path passes through.</p>
             * 
             * <strong>example:</strong>
             * <p>account</p>
             */
            public Builder viaObjectType(String viaObjectType) {
                this.viaObjectType = viaObjectType;
                return this;
            }

            public IndirectRelations build() {
                return new IndirectRelations(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetCollaborationGroupBusinessScopeOptionsResponseBody} extends {@link TeaModel}
     *
     * <p>GetCollaborationGroupBusinessScopeOptionsResponseBody</p>
     */
    public static class ObjectTypes extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("allDisabledReason")
        private String allDisabledReason;

        @com.aliyun.core.annotation.NameInMap("canSelectAll")
        private Boolean canSelectAll;

        @com.aliyun.core.annotation.NameInMap("displayName")
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        private ObjectTypes(Builder builder) {
            this.allDisabledReason = builder.allDisabledReason;
            this.canSelectAll = builder.canSelectAll;
            this.displayName = builder.displayName;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ObjectTypes create() {
            return builder().build();
        }

        /**
         * @return allDisabledReason
         */
        public String getAllDisabledReason() {
            return this.allDisabledReason;
        }

        /**
         * @return canSelectAll
         */
        public Boolean getCanSelectAll() {
            return this.canSelectAll;
        }

        /**
         * @return displayName
         */
        public String getDisplayName() {
            return this.displayName;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private String allDisabledReason; 
            private Boolean canSelectAll; 
            private String displayName; 
            private String name; 

            private Builder() {
            } 

            private Builder(ObjectTypes model) {
                this.allDisabledReason = model.allDisabledReason;
                this.canSelectAll = model.canSelectAll;
                this.displayName = model.displayName;
                this.name = model.name;
            } 

            /**
             * <p>The prompt when all data cannot be selected. The value is null if all data can be selected.</p>
             * 
             * <strong>example:</strong>
             * <p>You do not have permissions on all data of this object type</p>
             */
            public Builder allDisabledReason(String allDisabledReason) {
                this.allDisabledReason = allDisabledReason;
                return this;
            }

            /**
             * <p>Specifies whether you have permissions on all data of the object type.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder canSelectAll(Boolean canSelectAll) {
                this.canSelectAll = canSelectAll;
                return this;
            }

            /**
             * <p>The display name of the object type.</p>
             * 
             * <strong>example:</strong>
             * <p>Opportunity</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>The technical name of the object type.</p>
             * 
             * <strong>example:</strong>
             * <p>opportunity</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public ObjectTypes build() {
                return new ObjectTypes(this);
            } 

        } 

    }
}
