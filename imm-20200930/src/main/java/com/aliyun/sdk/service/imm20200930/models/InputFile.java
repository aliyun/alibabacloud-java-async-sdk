// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.imm20200930.models;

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
 * {@link InputFile} extends {@link TeaModel}
 *
 * <p>InputFile</p>
 */
public class InputFile extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Addresses")
    private java.util.List<Address> addresses;

    @com.aliyun.core.annotation.NameInMap("Album")
    private String album;

    @com.aliyun.core.annotation.NameInMap("AlbumArtist")
    private String albumArtist;

    @com.aliyun.core.annotation.NameInMap("Artist")
    private String artist;

    @com.aliyun.core.annotation.NameInMap("Composer")
    private String composer;

    @com.aliyun.core.annotation.NameInMap("ContentType")
    private String contentType;

    @com.aliyun.core.annotation.NameInMap("CustomId")
    private String customId;

    @com.aliyun.core.annotation.NameInMap("CustomLabels")
    private java.util.Map<String, ?> customLabels;

    @com.aliyun.core.annotation.NameInMap("Figures")
    private java.util.List<Figures> figures;

    @com.aliyun.core.annotation.NameInMap("FileHash")
    private String fileHash;

    @com.aliyun.core.annotation.NameInMap("Labels")
    private java.util.List<Label> labels;

    @com.aliyun.core.annotation.NameInMap("LatLong")
    private String latLong;

    @com.aliyun.core.annotation.NameInMap("MediaType")
    private String mediaType;

    @com.aliyun.core.annotation.NameInMap("OSSURI")
    private String OSSURI;

    @com.aliyun.core.annotation.NameInMap("Performer")
    private String performer;

    @com.aliyun.core.annotation.NameInMap("ProduceTime")
    private String produceTime;

    @com.aliyun.core.annotation.NameInMap("Title")
    private String title;

    @com.aliyun.core.annotation.NameInMap("URI")
    private String URI;

    private InputFile(Builder builder) {
        this.addresses = builder.addresses;
        this.album = builder.album;
        this.albumArtist = builder.albumArtist;
        this.artist = builder.artist;
        this.composer = builder.composer;
        this.contentType = builder.contentType;
        this.customId = builder.customId;
        this.customLabels = builder.customLabels;
        this.figures = builder.figures;
        this.fileHash = builder.fileHash;
        this.labels = builder.labels;
        this.latLong = builder.latLong;
        this.mediaType = builder.mediaType;
        this.OSSURI = builder.OSSURI;
        this.performer = builder.performer;
        this.produceTime = builder.produceTime;
        this.title = builder.title;
        this.URI = builder.URI;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static InputFile create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return addresses
     */
    public java.util.List<Address> getAddresses() {
        return this.addresses;
    }

    /**
     * @return album
     */
    public String getAlbum() {
        return this.album;
    }

    /**
     * @return albumArtist
     */
    public String getAlbumArtist() {
        return this.albumArtist;
    }

    /**
     * @return artist
     */
    public String getArtist() {
        return this.artist;
    }

    /**
     * @return composer
     */
    public String getComposer() {
        return this.composer;
    }

    /**
     * @return contentType
     */
    public String getContentType() {
        return this.contentType;
    }

    /**
     * @return customId
     */
    public String getCustomId() {
        return this.customId;
    }

    /**
     * @return customLabels
     */
    public java.util.Map<String, ?> getCustomLabels() {
        return this.customLabels;
    }

    /**
     * @return figures
     */
    public java.util.List<Figures> getFigures() {
        return this.figures;
    }

    /**
     * @return fileHash
     */
    public String getFileHash() {
        return this.fileHash;
    }

    /**
     * @return labels
     */
    public java.util.List<Label> getLabels() {
        return this.labels;
    }

    /**
     * @return latLong
     */
    public String getLatLong() {
        return this.latLong;
    }

    /**
     * @return mediaType
     */
    public String getMediaType() {
        return this.mediaType;
    }

    /**
     * @return OSSURI
     */
    public String getOSSURI() {
        return this.OSSURI;
    }

    /**
     * @return performer
     */
    public String getPerformer() {
        return this.performer;
    }

    /**
     * @return produceTime
     */
    public String getProduceTime() {
        return this.produceTime;
    }

    /**
     * @return title
     */
    public String getTitle() {
        return this.title;
    }

    /**
     * @return URI
     */
    public String getURI() {
        return this.URI;
    }

    public static final class Builder {
        private java.util.List<Address> addresses; 
        private String album; 
        private String albumArtist; 
        private String artist; 
        private String composer; 
        private String contentType; 
        private String customId; 
        private java.util.Map<String, ?> customLabels; 
        private java.util.List<Figures> figures; 
        private String fileHash; 
        private java.util.List<Label> labels; 
        private String latLong; 
        private String mediaType; 
        private String OSSURI; 
        private String performer; 
        private String produceTime; 
        private String title; 
        private String URI; 

        private Builder() {
        } 

        private Builder(InputFile model) {
            this.addresses = model.addresses;
            this.album = model.album;
            this.albumArtist = model.albumArtist;
            this.artist = model.artist;
            this.composer = model.composer;
            this.contentType = model.contentType;
            this.customId = model.customId;
            this.customLabels = model.customLabels;
            this.figures = model.figures;
            this.fileHash = model.fileHash;
            this.labels = model.labels;
            this.latLong = model.latLong;
            this.mediaType = model.mediaType;
            this.OSSURI = model.OSSURI;
            this.performer = model.performer;
            this.produceTime = model.produceTime;
            this.title = model.title;
            this.URI = model.URI;
        } 

        /**
         * <p>The list of address information.</p>
         * <blockquote>
         * <p>Notice: This field takes effect only for the UpdateFileMeta and BatchUpdateFileMeta operations.</notice></p>
         * </blockquote>
         */
        public Builder addresses(java.util.List<Address> addresses) {
            this.addresses = addresses;
            return this;
        }

        /**
         * <p>The album.</p>
         * 
         * <strong>example:</strong>
         * <p>FirstAlbum</p>
         */
        public Builder album(String album) {
            this.album = album;
            return this;
        }

        /**
         * <p>The album artist.</p>
         * 
         * <strong>example:</strong>
         * <p>Jane</p>
         */
        public Builder albumArtist(String albumArtist) {
            this.albumArtist = albumArtist;
            return this;
        }

        /**
         * <p>The artist.</p>
         * 
         * <strong>example:</strong>
         * <p>Jane</p>
         */
        public Builder artist(String artist) {
            this.artist = artist;
            return this;
        }

        /**
         * <p>The composer.</p>
         * 
         * <strong>example:</strong>
         * <p>Jane</p>
         */
        public Builder composer(String composer) {
            this.composer = composer;
            return this;
        }

        /**
         * <p>Optional. Leave this field empty in most cases. The content type (MIME type) of the file.</p>
         * 
         * <strong>example:</strong>
         * <p>image/jpeg</p>
         */
        public Builder contentType(String contentType) {
            this.contentType = contentType;
            return this;
        }

        /**
         * <p>Optional. The custom ID of the file. After the file is indexed into the dataset, this ID is stored as an attribute of the row metadata to associate and map the file with your business system. You can specify this value based on your business requirements, such as associating a URI with an ID in your system. Specify a globally unique value.</p>
         * <p>During queries, this field supports prefix queries and sorting. For more information, see <a href="https://help.aliyun.com/document_detail/2743991.html">Supported fields and operators</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>member-image-id-0001</p>
         */
        public Builder customId(String customId) {
            this.customId = customId;
            return this;
        }

        /**
         * <p>Optional. The list of custom labels for the file. This field stores custom key names and key-value pairs for your business. You can use these labels as filters during queries. For more information, see <a href="https://help.aliyun.com/document_detail/2743991.html">Supported fields and operators</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *       &quot;MemberName&quot;: &quot;Tim&quot;,
         *       &quot;Enabled&quot;: &quot;True&quot;,
         *       &quot;ItemCount&quot;: &quot;10&quot;
         * }</p>
         */
        public Builder customLabels(java.util.Map<String, ?> customLabels) {
            this.customLabels = customLabels;
            return this;
        }

        /**
         * <p>Optional. The list of figures to be updated. This field is used to remove a figure from a figure group or modify a figure group. For more information, see <a href="https://help.aliyun.com/document_detail/477175.html">Face clustering</a>.</p>
         * <blockquote>
         * <p>Notice: This field takes effect only for the UpdateFileMeta and BatchUpdateFileMeta operations.</notice></p>
         * </blockquote>
         */
        public Builder figures(java.util.List<Figures> figures) {
            this.figures = figures;
            return this;
        }

        /**
         * <p>Optional. Leave this field empty in most cases. The hash value of the file. This field is required only when the URI is a PDS URI.</p>
         * 
         * <strong>example:</strong>
         * <p>1d9c280a7c4f67f7ef873e28449dbe17</p>
         */
        public Builder fileHash(String fileHash) {
            this.fileHash = fileHash;
            return this;
        }

        /**
         * <p>The list of intelligent labels.</p>
         * <blockquote>
         * <p>Notice: This field takes effect only for the UpdateFileMeta and BatchUpdateFileMeta operations.</notice></p>
         * </blockquote>
         */
        public Builder labels(java.util.List<Label> labels) {
            this.labels = labels;
            return this;
        }

        /**
         * <p>The GPS latitude and longitude information.</p>
         * 
         * <strong>example:</strong>
         * <p>30.134390,120.074997</p>
         */
        public Builder latLong(String latLong) {
            this.latLong = latLong;
            return this;
        }

        /**
         * <p>Optional. Leave this field empty in most cases. The media type of the file.</p>
         * 
         * <strong>example:</strong>
         * <p>image</p>
         */
        public Builder mediaType(String mediaType) {
            this.mediaType = mediaType;
            return this;
        }

        /**
         * <p>Optional. Leave this field empty in most cases. The path of the OSS file. This field is optional only when the URI is a PDS URI.</p>
         * 
         * <strong>example:</strong>
         * <p>oss://test-bucket/test-object.jpg</p>
         */
        public Builder OSSURI(String OSSURI) {
            this.OSSURI = OSSURI;
            return this;
        }

        /**
         * <p>The performer.</p>
         * 
         * <strong>example:</strong>
         * <p>Jane</p>
         */
        public Builder performer(String performer) {
            this.performer = performer;
            return this;
        }

        /**
         * <p>The time when the photo was taken.</p>
         * 
         * <strong>example:</strong>
         * <p>2021-06-29T14:50:13.011643661+08:00</p>
         */
        public Builder produceTime(String produceTime) {
            this.produceTime = produceTime;
            return this;
        }

        /**
         * <p>The title of the file.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder title(String title) {
            this.title = title;
            return this;
        }

        /**
         * <p>Required. The URI of the file object to be indexed or whose metadata is to be updated in the current request. OSS and PDS URIs are supported.</p>
         * <p>The format of an OSS URI is <code>oss://${Bucket}/${Object}</code>, where <code>${Bucket}</code> is the name of the OSS bucket that resides in the same region as the current project, and <code>${Object}</code> is the full path of the file including the file name extension.</p>
         * <p>The format of a PDS URI is <code>pds://domains/${domain}/drives/${drive}/files/${file}/revisions/${revision}</code>.</p>
         * <blockquote>
         * <p>Notice: URIs that start with <code>HTTP</code> are not supported.</notice></p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>oss://test-bucket/test-object</p>
         */
        public Builder URI(String URI) {
            this.URI = URI;
            return this;
        }

        public InputFile build() {
            return new InputFile(this);
        } 

    } 

    /**
     * 
     * {@link InputFile} extends {@link TeaModel}
     *
     * <p>InputFile</p>
     */
    public static class Figures extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FigureClusterId")
        private String figureClusterId;

        @com.aliyun.core.annotation.NameInMap("FigureId")
        private String figureId;

        @com.aliyun.core.annotation.NameInMap("FigureType")
        private String figureType;

        private Figures(Builder builder) {
            this.figureClusterId = builder.figureClusterId;
            this.figureId = builder.figureId;
            this.figureType = builder.figureType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Figures create() {
            return builder().build();
        }

        /**
         * @return figureClusterId
         */
        public String getFigureClusterId() {
            return this.figureClusterId;
        }

        /**
         * @return figureId
         */
        public String getFigureId() {
            return this.figureId;
        }

        /**
         * @return figureType
         */
        public String getFigureType() {
            return this.figureType;
        }

        public static final class Builder {
            private String figureClusterId; 
            private String figureId; 
            private String figureType; 

            private Builder() {
            } 

            private Builder(Figures model) {
                this.figureClusterId = model.figureClusterId;
                this.figureId = model.figureId;
                this.figureType = model.figureType;
            } 

            /**
             * <p>The ID of the figure cluster. This includes the following reserved special cluster ID names:</p>
             * <ul>
             * <li><p>figure-cluster-id-independent: The face does not have a suitable group at the moment. When new images are added to the dataset and face clustering is performed, this face may be assigned to a group.</p>
             * </li>
             * <li><p>figure-cluster-id-unavailable: The face has not been clustered yet. That is, face clustering has not been performed after new images are added to the dataset.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Cluster-dbe72fec-b84c-4ab6-885b-3678e64****</p>
             */
            public Builder figureClusterId(String figureClusterId) {
                this.figureClusterId = figureClusterId;
                return this;
            }

            /**
             * <p>The ID of the figure object.</p>
             * 
             * <strong>example:</strong>
             * <p>2cb3c51e-b406-4b0c-af1b-897d88e1****</p>
             */
            public Builder figureId(String figureId) {
                this.figureId = figureId;
                return this;
            }

            /**
             * <p>The figure type. Set this field to the fixed value <code>face</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>face</p>
             */
            public Builder figureType(String figureType) {
                this.figureType = figureType;
                return this;
            }

            public Figures build() {
                return new Figures(this);
            } 

        } 

    }
}
