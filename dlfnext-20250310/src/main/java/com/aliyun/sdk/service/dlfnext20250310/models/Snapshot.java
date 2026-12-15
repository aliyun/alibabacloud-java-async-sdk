// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dlfnext20250310.models;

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
 * {@link Snapshot} extends {@link TeaModel}
 *
 * <p>Snapshot</p>
 */
public class Snapshot extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("baseManifestList")
    private String baseManifestList;

    @com.aliyun.core.annotation.NameInMap("changelogManifestList")
    private String changelogManifestList;

    @com.aliyun.core.annotation.NameInMap("changelogRecordCount")
    private Long changelogRecordCount;

    @com.aliyun.core.annotation.NameInMap("commitIdentifier")
    private Long commitIdentifier;

    @com.aliyun.core.annotation.NameInMap("commitKind")
    private String commitKind;

    @com.aliyun.core.annotation.NameInMap("commitUser")
    private String commitUser;

    @com.aliyun.core.annotation.NameInMap("deltaManifestList")
    private String deltaManifestList;

    @com.aliyun.core.annotation.NameInMap("deltaRecordCount")
    private Long deltaRecordCount;

    @com.aliyun.core.annotation.NameInMap("id")
    private Long id;

    @com.aliyun.core.annotation.NameInMap("idString")
    private String idString;

    @com.aliyun.core.annotation.NameInMap("indexManifest")
    private String indexManifest;

    @com.aliyun.core.annotation.NameInMap("logOffsets")
    private java.util.Map<String, Long> logOffsets;

    @com.aliyun.core.annotation.NameInMap("parentIdString")
    private String parentIdString;

    @com.aliyun.core.annotation.NameInMap("schemaId")
    private Long schemaId;

    @com.aliyun.core.annotation.NameInMap("sequenceNumber")
    private Long sequenceNumber;

    @com.aliyun.core.annotation.NameInMap("statistics")
    private String statistics;

    @com.aliyun.core.annotation.NameInMap("summary")
    private java.util.Map<String, String> summary;

    @com.aliyun.core.annotation.NameInMap("timeMillis")
    private Long timeMillis;

    @com.aliyun.core.annotation.NameInMap("totalRecordCount")
    private Long totalRecordCount;

    @com.aliyun.core.annotation.NameInMap("version")
    private Integer version;

    @com.aliyun.core.annotation.NameInMap("watermark")
    private Long watermark;

    private Snapshot(Builder builder) {
        this.baseManifestList = builder.baseManifestList;
        this.changelogManifestList = builder.changelogManifestList;
        this.changelogRecordCount = builder.changelogRecordCount;
        this.commitIdentifier = builder.commitIdentifier;
        this.commitKind = builder.commitKind;
        this.commitUser = builder.commitUser;
        this.deltaManifestList = builder.deltaManifestList;
        this.deltaRecordCount = builder.deltaRecordCount;
        this.id = builder.id;
        this.idString = builder.idString;
        this.indexManifest = builder.indexManifest;
        this.logOffsets = builder.logOffsets;
        this.parentIdString = builder.parentIdString;
        this.schemaId = builder.schemaId;
        this.sequenceNumber = builder.sequenceNumber;
        this.statistics = builder.statistics;
        this.summary = builder.summary;
        this.timeMillis = builder.timeMillis;
        this.totalRecordCount = builder.totalRecordCount;
        this.version = builder.version;
        this.watermark = builder.watermark;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Snapshot create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return baseManifestList
     */
    public String getBaseManifestList() {
        return this.baseManifestList;
    }

    /**
     * @return changelogManifestList
     */
    public String getChangelogManifestList() {
        return this.changelogManifestList;
    }

    /**
     * @return changelogRecordCount
     */
    public Long getChangelogRecordCount() {
        return this.changelogRecordCount;
    }

    /**
     * @return commitIdentifier
     */
    public Long getCommitIdentifier() {
        return this.commitIdentifier;
    }

    /**
     * @return commitKind
     */
    public String getCommitKind() {
        return this.commitKind;
    }

    /**
     * @return commitUser
     */
    public String getCommitUser() {
        return this.commitUser;
    }

    /**
     * @return deltaManifestList
     */
    public String getDeltaManifestList() {
        return this.deltaManifestList;
    }

    /**
     * @return deltaRecordCount
     */
    public Long getDeltaRecordCount() {
        return this.deltaRecordCount;
    }

    /**
     * @return id
     */
    public Long getId() {
        return this.id;
    }

    /**
     * @return idString
     */
    public String getIdString() {
        return this.idString;
    }

    /**
     * @return indexManifest
     */
    public String getIndexManifest() {
        return this.indexManifest;
    }

    /**
     * @return logOffsets
     */
    public java.util.Map<String, Long> getLogOffsets() {
        return this.logOffsets;
    }

    /**
     * @return parentIdString
     */
    public String getParentIdString() {
        return this.parentIdString;
    }

    /**
     * @return schemaId
     */
    public Long getSchemaId() {
        return this.schemaId;
    }

    /**
     * @return sequenceNumber
     */
    public Long getSequenceNumber() {
        return this.sequenceNumber;
    }

    /**
     * @return statistics
     */
    public String getStatistics() {
        return this.statistics;
    }

    /**
     * @return summary
     */
    public java.util.Map<String, String> getSummary() {
        return this.summary;
    }

    /**
     * @return timeMillis
     */
    public Long getTimeMillis() {
        return this.timeMillis;
    }

    /**
     * @return totalRecordCount
     */
    public Long getTotalRecordCount() {
        return this.totalRecordCount;
    }

    /**
     * @return version
     */
    public Integer getVersion() {
        return this.version;
    }

    /**
     * @return watermark
     */
    public Long getWatermark() {
        return this.watermark;
    }

    public static final class Builder {
        private String baseManifestList; 
        private String changelogManifestList; 
        private Long changelogRecordCount; 
        private Long commitIdentifier; 
        private String commitKind; 
        private String commitUser; 
        private String deltaManifestList; 
        private Long deltaRecordCount; 
        private Long id; 
        private String idString; 
        private String indexManifest; 
        private java.util.Map<String, Long> logOffsets; 
        private String parentIdString; 
        private Long schemaId; 
        private Long sequenceNumber; 
        private String statistics; 
        private java.util.Map<String, String> summary; 
        private Long timeMillis; 
        private Long totalRecordCount; 
        private Integer version; 
        private Long watermark; 

        private Builder() {
        } 

        private Builder(Snapshot model) {
            this.baseManifestList = model.baseManifestList;
            this.changelogManifestList = model.changelogManifestList;
            this.changelogRecordCount = model.changelogRecordCount;
            this.commitIdentifier = model.commitIdentifier;
            this.commitKind = model.commitKind;
            this.commitUser = model.commitUser;
            this.deltaManifestList = model.deltaManifestList;
            this.deltaRecordCount = model.deltaRecordCount;
            this.id = model.id;
            this.idString = model.idString;
            this.indexManifest = model.indexManifest;
            this.logOffsets = model.logOffsets;
            this.parentIdString = model.parentIdString;
            this.schemaId = model.schemaId;
            this.sequenceNumber = model.sequenceNumber;
            this.statistics = model.statistics;
            this.summary = model.summary;
            this.timeMillis = model.timeMillis;
            this.totalRecordCount = model.totalRecordCount;
            this.version = model.version;
            this.watermark = model.watermark;
        } 

        /**
         * <p>The name of the base manifest list file.</p>
         * 
         * <strong>example:</strong>
         * <p>manifest-list-0c6fcaa1-b6bc-413d-9634-6471cce4f37e-2</p>
         */
        public Builder baseManifestList(String baseManifestList) {
            this.baseManifestList = baseManifestList;
            return this;
        }

        /**
         * <p>The name of the manifest list file that records all changelog records generated by this snapshot.</p>
         * 
         * <strong>example:</strong>
         * <p>manifest-list-0c6fcaa1-b6bc-413d-9634-6471cce4f37e-4</p>
         */
        public Builder changelogManifestList(String changelogManifestList) {
            this.changelogManifestList = changelogManifestList;
            return this;
        }

        /**
         * <p>The number of changelog records generated by this snapshot.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder changelogRecordCount(Long changelogRecordCount) {
            this.changelogRecordCount = changelogRecordCount;
            return this;
        }

        /**
         * <p>The transaction ID for streaming writes.</p>
         * 
         * <strong>example:</strong>
         * <p>9223372036854775807</p>
         */
        public Builder commitIdentifier(Long commitIdentifier) {
            this.commitIdentifier = commitIdentifier;
            return this;
        }

        /**
         * <p>The streaming write type. Valid values: APPEND, COMPACT, OVERWRITE, and ANALYZE.</p>
         * 
         * <strong>example:</strong>
         * <p>COMPACT</p>
         */
        public Builder commitKind(String commitKind) {
            this.commitKind = commitKind;
            return this;
        }

        /**
         * <p>The commit user, typically a UUID, used to resume streaming writes.</p>
         * 
         * <strong>example:</strong>
         * <p>446aac61-bd5c-4fa0-8b14-846fa8810651</p>
         */
        public Builder commitUser(String commitUser) {
            this.commitUser = commitUser;
            return this;
        }

        /**
         * <p>The name of the manifest list file that records all new changes in this snapshot.</p>
         * 
         * <strong>example:</strong>
         * <p>manifest-list-0c6fcaa1-b6bc-413d-9634-6471cce4f37e-3</p>
         */
        public Builder deltaManifestList(String deltaManifestList) {
            this.deltaManifestList = deltaManifestList;
            return this;
        }

        /**
         * <p>The number of new change records in this snapshot.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder deltaRecordCount(Long deltaRecordCount) {
            this.deltaRecordCount = deltaRecordCount;
            return this;
        }

        /**
         * <p>The snapshot ID.</p>
         * 
         * <strong>example:</strong>
         * <p>6</p>
         */
        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        /**
         * <p>The string representation of the snapshot ID.</p>
         * 
         * <strong>example:</strong>
         * <p>6</p>
         */
        public Builder idString(String idString) {
            this.idString = idString;
            return this;
        }

        /**
         * <p>The name of the manifest file that records all index files of the table.</p>
         * 
         * <strong>example:</strong>
         * <p>index-manifest-7cbdaa47-9578-43ac-ae6e-a7ec0486bba8-0</p>
         */
        public Builder indexManifest(String indexManifest) {
            this.indexManifest = indexManifest;
            return this;
        }

        /**
         * <p>The log offsets at the time of this commit.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;0&quot;:1}</p>
         */
        public Builder logOffsets(java.util.Map<String, Long> logOffsets) {
            this.logOffsets = logOffsets;
            return this;
        }

        /**
         * <p>The string representation of the parent snapshot ID.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder parentIdString(String parentIdString) {
            this.parentIdString = parentIdString;
            return this;
        }

        /**
         * <p>The table schema ID when this snapshot was generated.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder schemaId(Long schemaId) {
            this.schemaId = schemaId;
            return this;
        }

        /**
         * <p>The snapshot sequence number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder sequenceNumber(Long sequenceNumber) {
            this.sequenceNumber = sequenceNumber;
            return this;
        }

        /**
         * <p>The name of the table statistics information file.</p>
         * 
         * <strong>example:</strong>
         * <p>stat-82c50592-2179-447b-906b-6fdb10ef32c6-0</p>
         */
        public Builder statistics(String statistics) {
            this.statistics = statistics;
            return this;
        }

        /**
         * <p>The summary.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;operation&quot;:&quot;append&quot;,&quot;total-records&quot;:&quot;3&quot;}</p>
         */
        public Builder summary(java.util.Map<String, String> summary) {
            this.summary = summary;
            return this;
        }

        /**
         * <p>The commit time as a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1741701564261</p>
         */
        public Builder timeMillis(Long timeMillis) {
            this.timeMillis = timeMillis;
            return this;
        }

        /**
         * <p>The total number of records for all changes in this snapshot.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        public Builder totalRecordCount(Long totalRecordCount) {
            this.totalRecordCount = totalRecordCount;
            return this;
        }

        /**
         * <p>The snapshot file format version. The current version is 3.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder version(Integer version) {
            this.version = version;
            return this;
        }

        /**
         * <p>The watermark value.</p>
         * 
         * <strong>example:</strong>
         * <p>-9223372036854775808</p>
         */
        public Builder watermark(Long watermark) {
            this.watermark = watermark;
            return this;
        }

        public Snapshot build() {
            return new Snapshot(this);
        } 

    } 

}
